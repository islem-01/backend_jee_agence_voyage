<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt"  prefix="fmt" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Mes Réservations</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="container">
  <h1>
    ${sessionScope.userConnecte.role == 'ADMIN' ? 'Toutes les réservations' : 'Mes réservations'}
  </h1>

  <c:choose>
    <c:when test="${empty reservations}">
      <p>Aucune réservation.</p>
    </c:when>
    <c:otherwise>
      <table border="1">
        <tr>
          <th>#</th><th>Hôtel / Chambre</th><th>Arrivée</th>
          <th>Départ</th><th>Personnes</th><th>Statut</th><th>Actions</th>
        </tr>
        <c:forEach items="${reservations}" var="r">
          <tr>
            <td>${r.idReservation}</td>
            <td>${r.chambre.hotel.nomHotel} — ${r.chambre.type}</td>
            <td><fmt:formatDate value="${r.dateArrivee}" pattern="dd/MM/yyyy"/></td>
            <td><fmt:formatDate value="${r.dateDepart}"  pattern="dd/MM/yyyy"/></td>
            <td>${r.nombrePersonnes}</td>
            <td class="statut-${r.statut}">${r.statut}</td>
            <td>
              <c:if test="${r.statut == 'EN_ATTENTE'}">
                <a href="${pageContext.request.contextPath}/reservations?action=annuler&id=${r.idReservation}"
                   onclick="return confirm('Annuler cette réservation ?')">Annuler</a>
              </c:if>
              <c:if test="${sessionScope.userConnecte.role == 'ADMIN' and r.statut == 'EN_ATTENTE'}">
                | <a href="${pageContext.request.contextPath}/reservations?action=confirmer&id=${r.idReservation}">
                  Confirmer
                </a>
              </c:if>
            </td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>
</div>
</body>
</html>