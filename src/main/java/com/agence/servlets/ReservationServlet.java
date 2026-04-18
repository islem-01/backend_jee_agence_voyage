package com.agence.servlets;

import com.agence.dao.ChambreDAO;
import com.agence.dao.ReservationDAO;
import com.agence.entities.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * CRUD Réservations.
 * Chapitre 3 : session pour récupérer le client connecté
 */
@WebServlet(name = "ReservationServlet", value = "/reservations")
public class ReservationServlet extends HttpServlet {

    private final ReservationDAO reservDAO   = new ReservationDAO();
    private final ChambreDAO     chambreDAO  = new ChambreDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Vérification session (Ch.3)
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userConnecte") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        String action = req.getParameter("action");
        User user = (User) session.getAttribute("userConnecte");

        if ("form".equals(action)) {
            // Formulaire nouvelle réservation
            int chambreId = Integer.parseInt(req.getParameter("chambreId"));
            Chambre chambre = chambreDAO.trouverParId(chambreId);
            req.setAttribute("chambre", chambre);
            req.getRequestDispatcher("/WEB-INF/jsp/reservationForm.jsp")
               .forward(req, resp);

        } else if ("annuler".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            reservDAO.changerStatut(id, "ANNULEE");
            resp.sendRedirect(req.getContextPath() + "/reservations");

        } else if ("confirmer".equals(action) && "ADMIN".equals(user.getRole())) {
            int id = Integer.parseInt(req.getParameter("id"));
            reservDAO.changerStatut(id, "CONFIRMEE");
            resp.sendRedirect(req.getContextPath() + "/reservations");

        } else {
            // Lister les réservations
            List<Reservation> reservations;
            if ("ADMIN".equals(user.getRole())) {
                reservations = reservDAO.listerTous();
            } else {
                reservations = reservDAO.listerParClient(user.getIdUser());
            }
            req.setAttribute("reservations", reservations);
            req.getRequestDispatcher("/WEB-INF/jsp/reservations.jsp")
               .forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userConnecte") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            int    chambreId      = Integer.parseInt(req.getParameter("chambreId"));
            Date   dateArrivee    = sdf.parse(req.getParameter("dateArrivee"));
            Date   dateDepart     = sdf.parse(req.getParameter("dateDepart"));
            int    nbPersonnes    = Integer.parseInt(req.getParameter("nombrePersonnes"));

            Client client = (Client) session.getAttribute("userConnecte");
            Chambre chambre = chambreDAO.trouverParId(chambreId);

            Reservation r = new Reservation(new Date(), dateArrivee,
                                            dateDepart, nbPersonnes,
                                            client, chambre);
            reservDAO.ajouter(r);
            resp.sendRedirect(req.getContextPath() + "/reservations");

        } catch (Exception e) {
            req.setAttribute("erreur", "Erreur lors de la réservation : " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/reservationForm.jsp")
               .forward(req, resp);
        }
    }
}



