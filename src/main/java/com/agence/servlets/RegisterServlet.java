package com.agence.servlets;

import com.agence.dao.UserDAO;
import com.agence.entities.Client;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String nom     = req.getParameter("nom");
            String prenom  = req.getParameter("prenom");
            String email   = req.getParameter("email");
            String motPasse = req.getParameter("motPasse");
            String adresse = req.getParameter("adresse");
            String phone   = req.getParameter("phone");

            System.out.println("=== INSCRIPTION ===");
            System.out.println("Nom: " + nom + ", Prénom: " + prenom + ", Email: " + email);

            // ✅ CORRECTION BUG 2 : créer un Client (pas un User)
            // Sans cela, la table "clients" reste vide dans phpMyAdmin
            // et le cast (Client) dans ReservationServlet et AvisServlet plante
            Client client = new Client();
            client.setNom(nom);
            client.setPrenom(prenom);
            client.setEmail(email);
            client.setMotPasse(motPasse);
            client.setAdresse(adresse != null ? adresse : "");
            client.setPhone(phone != null ? phone : "");
            // setRole("CLIENT") est déjà appelé dans le constructeur Client()

            System.out.println("Avant insertion - rôle: " + client.getRole());

            Client saved = (Client) userDAO.ajouter(client);

            System.out.println("Après insertion - ID généré: "
                    + (saved != null ? saved.getIdUser() : "NULL"));

            resp.sendRedirect(req.getContextPath() + "/auth");

        } catch (Exception e) {
            System.out.println("ERREUR inscription: " + e.getMessage());
            e.printStackTrace();
            req.setAttribute("erreur", "Erreur: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/register.jsp").forward(req, resp);
        }
    }
}
