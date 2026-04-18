package com.agence.servlets;

import com.agence.dao.HotelDAO;
import com.agence.dao.ReservationDAO;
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
 * Tableau de bord admin.
 */
@WebServlet(name = "DashboardServlet", value = "/dashboard")
public class DashboardServlet extends HttpServlet {

    private final HotelDAO hotelDAO = new HotelDAO();
    private final UserDAO userDAO = new UserDAO();
    private final ReservationDAO reservDAO = new ReservationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Vérifier la session
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userConnecte") == null) {
            resp.sendRedirect(req.getContextPath() + "/auth");
            return;
        }

        User user = (User) session.getAttribute("userConnecte");

        // Vérifier le rôle admin
        if (!"ADMIN".equalsIgnoreCase(user.getRole())) {
            resp.sendRedirect(req.getContextPath() + "/hotels");
            return;
        }

        // Paramètre global : nom de l'application
        String appName = getServletContext().getInitParameter("appName");
        if (appName == null) appName = "Agence de Voyage";

        req.setAttribute("appName", appName);
        req.setAttribute("totalHotels", hotelDAO.listerTous().size());
        req.setAttribute("totalUsers", userDAO.listerTous().size());
        req.setAttribute("totalReservs", reservDAO.listerTous().size());
        req.setAttribute("hotels", hotelDAO.listerTous());
        req.setAttribute("reservations", reservDAO.listerTous());

        // Transfert vers la JSP dashboard
        req.getRequestDispatcher("/WEB-INF/jsp/dashboard.jsp")
                .forward(req, resp);
    }
}