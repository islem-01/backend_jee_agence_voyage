<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt"  prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Réserver une chambre</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="container">
  <h1>Nouvelle réservation</h1>

  <c:if test="${not empty erreur}">
    <p class="erreur">${erreur}</p>
  </c:if>

  <%-- Info chambre (relation Chambre → Hotel, Ch.3 EL) --%>
  <div class="info-box">
    <strong>${chambre.hotel.nomHotel}</strong> —
    Chambre ${chambre.type} —
    <fmt:formatNumber value="${chambre.prixParNuit}" pattern="#,##0.00"/> € / nuit
  </div>

  <form action="${pageContext.request.contextPath}/reservations" method="post" class="form-card">
    <input type="hidden" name="chambreId" value="${chambre.idChambre}" />

    <label>Date d'arrivée *
      <input type="date" name="dateArrivee" required />
    </label>

    <label>Date de départ *
      <input type="date" name="dateDepart" required />
    </label>

    <label>Nombre de personnes *
      <input type="number" name="nombrePersonnes" min="1"
             max="${chambre.capacite}" value="1" required />
    </label>

    <button type="submit" class="btn-primary">Confirmer la réservation</button>
    <a href="${pageContext.request.contextPath}/hotels">Annuler</a>
  </form>
</div>
</body>
</html>
