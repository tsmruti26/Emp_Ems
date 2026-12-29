package com.ems;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {
    private final UserDao dao;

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
        if (result.hasErrors() || user.getLoginId().isBlank() || password.length() < 8) {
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
        User user = dao.findByLoginId(loginId);
        if (user == null || !PasswordUtil.matches(password, user.getPasswordHash())) {
            model.addAttribute("error", "Invalid Login ID or password.");
            return "login";
        }
        request.getSession();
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
}
