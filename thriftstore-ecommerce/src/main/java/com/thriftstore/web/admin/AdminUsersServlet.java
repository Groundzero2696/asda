package com.thriftstore.web.admin;

import com.thriftstore.dao.UserDao;
import com.thriftstore.web.BaseServlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name="AdminUsersServlet", urlPatterns = {"/admin/users"})
public class AdminUsersServlet extends BaseServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try (var c = db(req)) {
            req.setAttribute("users", new UserDao(c).listAll());
        } catch (Exception e) {
            throw new ServletException(e);
        }
        req.getRequestDispatcher("/WEB-INF/jsp/admin/users.jsp").forward(req, resp);
    }
}

@WebServlet(name="AdminUserUpdateServlet", urlPatterns = {"/admin/user-update"})
class AdminUserUpdateServlet extends BaseServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        int id = safeInt(req.getParameter("id"), 0);
        String role = req.getParameter("role");
        boolean active = "true".equals(req.getParameter("active"));
        try (var c = db(req)) {
            new UserDao(c).updateRoleAndActive(id, role, active);
        } catch (Exception e) {
            throw new ServletException(e);
        }
        resp.sendRedirect(req.getContextPath() + "/admin/users");
    }

    private int safeInt(String s, int def) {
        try { return Integer.parseInt(s); } catch (Exception e) { return def; }
    }
}
