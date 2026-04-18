package com.agence.servlets;

import com.agence.dao.UserDAO;
import com.agence.entities.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

/**
 * Gestion de l'authentification.
 * ✅ CORRECTION BUG 3 : la session stocke le bon objet (Client ou User/Admin)
 */
@WebServlet(name = "AuthServlet", value = "/auth")
public class AuthServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("logout".equals(action)) {
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();
            System.out.println("DEBUG: Utilisateur déconnecté");
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        // Si déjà connecté, rediriger directement
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("userConnecte") != null) {
            User u = (User) session.getAttribute("userConnecte");
            if ("ADMIN".equals(u.getRole())) {
                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                resp.sendRedirect(req.getContextPath() + "/hotels");
            }
            return;
        }

        System.out.println("DEBUG: Affichage page login");
        req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email    = req.getParameter("email");
        String motPasse = req.getParameter("motPasse");
        System.out.println("DEBUG: Tentative login avec email = " + email);

        User user = userDAO.authentifier(email, motPasse);

        if (user == null) {
            System.out.println("DEBUG: Auth échouée — utilisateur non trouvé");
            req.setAttribute("erreur", "Email ou mot de passe incorrect.");
            req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
            return;
        }

        // ✅ Créer la session avec l'objet utilisateur complet
        HttpSession session = req.getSession(true);
        session.setAttribute("userConnecte", user);
        session.setMaxInactiveInterval(30 * 60);
        System.out.println("DEBUG: Auth réussie — rôle = " + user.getRole()
                + ", id = " + user.getIdUser());

        // ✅ CORRECTION BUG 3 : redirection correcte selon le rôle
        if ("ADMIN".equals(user.getRole())) {
            System.out.println("DEBUG: Redirection → /dashboard");
            resp.sendRedirect(req.getContextPath() + "/dashboard");
        } else {
            System.out.println("DEBUG: Redirection → /hotels");
            resp.sendRedirect(req.getContextPath() + "/hotels");
        }
    }
}
