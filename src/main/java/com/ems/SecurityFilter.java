package com.ems;

import java.io.IOException;
import java.util.UUID;
import javax.servlet.*;
import javax.servlet.http.*;

public class SecurityFilter implements Filter {
    public void init(FilterConfig c) {}
    public void destroy() {}

    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String nonce = UUID.randomUUID().toString().replace("-", "");
        request.setAttribute("nonce", nonce);
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("X-Frame-Options", "DENY");
        response.setHeader("Referrer-Policy", "same-origin");
        response.setHeader("Cache-Control", "no-store");
        response.setHeader("Content-Security-Policy",
            "default-src 'self'; style-src 'unsafe-inline'; script-src 'nonce-" + nonce
            + "'; form-action 'self'; frame-ancestors 'none'");

        HttpSession session = request.getSession();
        String token = (String) session.getAttribute("csrf");
        if (token == null) {
            token = UUID.randomUUID().toString();
            session.setAttribute("csrf", token);
        }
        if ("POST".equals(request.getMethod()) && !token.equals(request.getParameter("csrf"))) {
            response.sendRedirect(request.getRequestURI());
            return;
        }
        chain.doFilter(request, response);
    }
}