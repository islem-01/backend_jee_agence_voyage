package com.agence.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;       // <-- pour List
import java.util.Date;       // <-- pour Date

// Import des entités
import com.agence.entities.Avis;
import com.agence.entities.Note;
import com.agence.entities.Commentaire;
import com.agence.entities.Client;
import com.agence.entities.Hotel;

// Import des DAO
import com.agence.dao.AvisDAO;
import com.agence.dao.HotelDAO;

@WebServlet(name = "AvisServlet", value = "/avis")
public class AvisServlet extends HttpServlet {

    private final AvisDAO avisDAO = new AvisDAO();
    private final HotelDAO hotelDAO = new HotelDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int hotelId = Integer.parseInt(req.getParameter("hotelId"));
        List<Avis> avis = avisDAO.listerParHotel(hotelId);
        double moyenne = avisDAO.moyenneNotes(hotelId);

        req.setAttribute("avis", avis);
        req.setAttribute("moyenne", String.format("%.1f", moyenne));
        req.setAttribute("hotel", hotelDAO.trouverParId(hotelId));
        req.getRequestDispatcher("/WEB-INF/jsp/avis.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userConnecte") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        Client client = (Client) session.getAttribute("userConnecte");
        int hotelId = Integer.parseInt(req.getParameter("hotelId"));
        String type = req.getParameter("type");    // "note" | "commentaire"
        Hotel hotel = hotelDAO.trouverParId(hotelId);

        Avis avis;
        if ("note".equals(type)) {
            Note note = new Note();
            note.setValeur(Integer.parseInt(req.getParameter("valeur")));
            avis = note;
        } else {
            Commentaire c = new Commentaire();
            c.setTexte(req.getParameter("texte"));
            avis = c;
        }
        avis.setDateAvis(new Date());
        avis.setClient(client);
        avis.setHotel(hotel);
        avisDAO.ajouter(avis);

        resp.sendRedirect(req.getContextPath() + "/avis?hotelId=" + hotelId);
    }
}
