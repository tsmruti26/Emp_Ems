package com.ems;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {
    private static final int MAX_FAILURES = 5;
    private static final long LOCK_MS = 15 * 60 * 1000;
    private final UserDao dao;
    private final Map<String, long[]> failures = new ConcurrentHashMap<>();

    public UserController(UserDao dao) { this.dao = dao; }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.setDisallowedFields("id", "passwordHash");
    }

    @GetMapping({"/", "/register"})
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, BindingResult result,
                           @RequestParam String password, Model model) {
        if (result.hasErrors() || !valid(user.getName(), 100) || !valid(user.getLoginId(), 50)
                || !valid(user.getGender(), 10) || !valid(user.getAddress(), 255)
                || !valid(user.getCity(), 100) || !valid(user.getState(), 100)
                || user.getDob() == null || user.getDob().isAfter(java.time.LocalDate.now())
                || password.length() < 8 || password.length() > 128) {
            model.addAttribute("error", "Check the fields. Password needs 8+ characters.");
            return "register";
        }
        if (dao.findByLoginId(user.getLoginId()) != null) {
            model.addAttribute("error", "Login ID already taken.");
            return "register";
        }
        user.setPasswordHash(PasswordUtil.hash(password));
        dao.save(user);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() { return "login"; }

    @PostMapping("/login")
    public String login(@RequestParam String loginId, @RequestParam String password,
                        HttpServletRequest request, Model model) {
        String key = loginId.toLowerCase();
        long now = System.currentTimeMillis();
        failures.values().removeIf(f -> now - f[1] > LOCK_MS);
        long[] f = failures.get(key);
        boolean locked = f != null && f[0] >= MAX_FAILURES;
        User user = locked || password.length() > 128 ? null : dao.findByLoginId(loginId);
        if (user == null || !PasswordUtil.matches(password, user.getPasswordHash())) {
            if (!locked && loginId.length() <= 50) {
                failures.merge(key, new long[]{1, now}, (a, b) -> new long[]{a[0] + 1, now});
            }
            model.addAttribute("error", "Invalid Login ID or password.");
            return "login";
        }
        failures.remove(key);
        request.changeSessionId();
        request.getSession().setAttribute("userName", user.getName());
        return "redirect:/welcome";
    }

    @GetMapping("/welcome")
    public String welcome(HttpSession session, Model model) {
        if (session.getAttribute("userName") == null) return "redirect:/login";
        model.addAttribute("users", dao.findAll());
        return "welcome";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    private static boolean valid(String s, int max) {
        return s != null && !s.isBlank() && s.length() <= max;
    }
}