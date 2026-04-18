package com.agence.servlets;

import com.agence.dao.ChambreDAO;
import com.agence.dao.HotelDAO;
import com.agence.entities.Chambre;
import com.agence.entities.Hotel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ChambreServlet", value = "/chambres")
public class ChambreServlet extends HttpServlet {

    private final ChambreDAO chambreDAO = new ChambreDAO();
    private final HotelDAO hotelDAO = new HotelDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        String hotelStr = req.getParameter("hotelId");

        if ("form".equals(action)) {
            // Formulaire création chambre
            List<Hotel> hotels = hotelDAO.listerTous();
            req.setAttribute("hotels", hotels);
            String idStr = req.getParameter("id");
            if (idStr != null) {
                req.setAttribute("chambre",
                        chambreDAO.trouverParId(Integer.parseInt(idStr)));
            }
            req.getRequestDispatcher("/WEB-INF/jsp/chambreForm.jsp")
                    .forward(req, resp);

        } else if ("supprimer".equals(action)) {
            chambreDAO.supprimer(Integer.parseInt(req.getParameter("id")));
            resp.sendRedirect(req.getContextPath() + "/hotels?action=detail&id=" + hotelStr);

        } else {
            // Lister les chambres d'un hôtel
            int hotelId = Integer.parseInt(hotelStr);
            List<Chambre> chambres = chambreDAO.listerParHotel(hotelId);
            req.setAttribute("chambres", chambres);
            req.setAttribute("hotelId", hotelId);
            req.getRequestDispatcher("/WEB-INF/jsp/chambres.jsp")
                    .forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String idStr = req.getParameter("idChambre");
        String type = req.getParameter("type");
        int capacite = Integer.parseInt(req.getParameter("capacite"));
        double prix = Double.parseDouble(req.getParameter("prixParNuit"));
        boolean dispo = "true".equals(req.getParameter("disponibilite"));
        int hotelId = Integer.parseInt(req.getParameter("hotelId"));

        Hotel hotel = hotelDAO.trouverParId(hotelId);
        Chambre chambre = new Chambre(type, capacite, prix, dispo, hotel);

        if (idStr != null && !idStr.isEmpty()) {
            chambre.setIdChambre(Integer.parseInt(idStr));
            chambreDAO.modifier(chambre);
        } else {
            chambreDAO.ajouter(chambre);
        }

        resp.sendRedirect(req.getContextPath() +
                "/hotels?action=detail&id=" + hotelId);
    }
}
