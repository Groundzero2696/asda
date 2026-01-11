package com.thriftstore.web.filter;

import com.thriftstore.model.User;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AdminFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse w = (HttpServletResponse) res;

        User u = (User) r.getSession().getAttribute("authUser");
        if (u == null) {
            w.sendRedirect(r.getContextPath() + "/login");
            return;
        }
        if (!"ADMIN".equals(u.getRole())) {
            w.sendRedirect(r.getContextPath() + "/");
            return;
        }
        chain.doFilter(req, res);
    }
}
