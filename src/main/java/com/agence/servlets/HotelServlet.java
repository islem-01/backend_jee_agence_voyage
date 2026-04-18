package com.agence.servlets;

import com.agence.dao.HotelDAO;
import com.agence.entities.Hotel;
import com.agence.entities.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

/**
 * CRUD Hotels.
 * ✅ CORRECTION BUG 4 : verifierAdmin() retourne boolean pour stopper l'exécution
 */
@WebServlet(name = "HotelServlet", value = "/hotels")
public class HotelServlet extends HttpServlet {

    private final HotelDAO hotelDAO = new HotelDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if ("detail".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Hotel hotel = hotelDAO.trouverParId(id);
            req.setAttribute("hotel", hotel);
            req.getRequestDispatcher("/WEB-INF/jsp/hotelDetail.jsp")
                    .forward(req, resp);

        } else if ("form".equals(action)) {
            // ✅ Vérification admin avant d'afficher le formulaire
            if (!verifierAdmin(req, resp)) return;
            String idStr = req.getParameter("id");
            if (idStr != null) {
                Hotel hotel = hotelDAO.trouverParId(Integer.parseInt(idStr));
                req.setAttribute("hotel", hotel);
            }
            req.getRequestDispatcher("/WEB-INF/jsp/hotelForm.jsp")
                    .forward(req, resp);

        } else if ("supprimer".equals(action)) {
            // ✅ CORRECTION BUG 4 : si pas admin, on arrête ici
            if (!verifierAdmin(req, resp)) return;
            int id = Integer.parseInt(req.getParameter("id"));
            hotelDAO.supprimer(id);
            resp.sendRedirect(req.getContextPath() + "/hotels");

        } else {
            // Lister tous les hôtels (avec filtre optionnel)
            String ville  = req.getParameter("ville");
            String catStr = req.getParameter("categorie");
            int categorie = (catStr != null && !catStr.isEmpty())
                    ? Integer.parseInt(catStr) : 0;

            List<Hotel> hotels;
            if ((ville != null && !ville.isEmpty()) || categorie > 0) {
                hotels = hotelDAO.rechercher(ville, categorie);
            } else {
                hotels = hotelDAO.listerTous();
            }

            req.setAttribute("hotels", hotels);
            req.getRequestDispatcher("/WEB-INF/jsp/hotels.jsp")
                    .forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ✅ CORRECTION BUG 4 : arrêter si pas admin
        if (!verifierAdmin(req, resp)) return;

        String idStr      = req.getParameter("idHotel");
        String nomHotel   = req.getParameter("nomHotel");
        String ville      = req.getParameter("ville");
        String adresse    = req.getParameter("adresse");
        int    categorie  = Integer.parseInt(req.getParameter("categorie"));
        String description = req.getParameter("description");

        Hotel hotel = new Hotel(nomHotel, ville, adresse, categorie, description);

        if (idStr != null && !idStr.isEmpty()) {
            hotel.setIdHotel(Integer.parseInt(idStr));
            hotelDAO.modifier(hotel);
        } else {
            hotelDAO.ajouter(hotel);
        }

        resp.sendRedirect(req.getContextPath() + "/hotels");
    }

    /**
     * ✅ CORRECTION BUG 4 : retourne false si non autorisé (l'appelant doit faire return)
     */
    private boolean verifierAdmin(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userConnecte") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return false;
        }
        User u = (User) session.getAttribute("userConnecte");
        if (!"ADMIN".equals(u.getRole())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Accès réservé aux administrateurs.");
            return false;
        }
        return true;
    }
}
