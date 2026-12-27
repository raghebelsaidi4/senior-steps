package net.senior.web.security;

import net.senior.bll.SeniorBLGateway;
import net.senior.bll.exception.BusinessException;
import net.senior.common.bean.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet({"/login", "/logout", "/register"})
public class AuthServlet extends HttpServlet {
    private final SeniorBLGateway gateway = new SeniorBLGateway();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getServletPath().equals("/logout")) { resp.sendError(405); return; }
        view(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getServletPath();
        if (path.equals("/logout")) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        try {
            if (path.equals("/register")) {
                ConsumerBean c = new ConsumerBean();
                c.setFullname(req.getParameter("fullname"));
                c.setEmail(req.getParameter("email"));
                c.setPhone(req.getParameter("phone"));
                c.setGender(req.getParameter("gender"));
                c.setPassword(req.getParameter("password"));
                gateway.registerConsumer(c);
                resp.sendRedirect(req.getContextPath() + "/login");
                return;
            }
            AuthUser user = authenticate(req.getParameter("role"), req.getParameter("login"), req.getParameter("password"));
            if (user != null) {
                req.changeSessionId(); // يمنع session fixation
                req.getSession().removeAttribute("csrf");
                req.getSession().setAttribute("user", user);
                req.setAttribute("loginOk", true);
                resp.sendRedirect(req.getContextPath() + "/");
                return;
            }
            req.setAttribute("error", "بيانات الدخول غير صحيحة");
        } catch (BusinessException | IllegalArgumentException e) {
            req.setAttribute("error", path.equals("/login") ? "بيانات الدخول غير صحيحة" : e.getMessage());
        }
        view(req, resp);
    }

    private AuthUser authenticate(String role, String login, String password) {
        if ("ADMIN".equals(role)) {
            AdminUserBean a = gateway.authenticateAdmin(login, password);
            return new AuthUser(role, a.getId(), null, null);
        }
        if ("PROVIDER".equals(role)) {
            ProviderUserBean p = gateway.authenticateProviderUser(login, password);
            return p == null ? null : new AuthUser(role, p.getId(), p.getProviderId(), p.getBranchId());
        }
        ConsumerBean c = gateway.authenticateConsumer(login, password);
        return c == null ? null : new AuthUser("CONSUMER", c.getId(), null, null);
    }

    private void view(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getServletPath().equals("/register") ? "register" : "login";
        req.getRequestDispatcher("/WEB-INF/views/auth/" + name + ".jsp").forward(req, resp);
    }
}
