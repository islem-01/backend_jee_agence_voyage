<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt"  prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>${hotel.nomHotel}</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="container">
  <a href="${pageContext.request.contextPath}/hotels">← Retour à la liste</a>

  <h1>${hotel.nomHotel}</h1>
  <p><strong>Ville :</strong> ${hotel.ville}</p>
  <p><strong>Adresse :</strong> ${hotel.adresse}</p>
  <p><strong>Catégorie :</strong>
    <c:forEach var="i" begin="1" end="${hotel.categorie}">★</c:forEach>
  </p>
  <p>${hotel.description}</p>

  <h2>Chambres</h2>

  <%-- Chambres — relation OneToMany (Ch.3) --%>
  <c:choose>
    <c:when test="${empty hotel.chambres}">
      <p>Aucune chambre enregistrée.</p>
    </c:when>
    <c:otherwise>
      <table border="1">
        <tr>
          <th>Type</th><th>Capacité</th>
          <th>Prix/nuit (€)</th><th>Disponible</th><th>Action</th>
        </tr>
        <c:forEach items="${hotel.chambres}" var="c">
          <tr>
            <td>${c.type}</td>
            <td>${c.capacite}</td>
            <td><fmt:formatNumber value="${c.prixParNuit}" pattern="#,##0.00"/></td>
            <td>
              <%-- Ch.3 : opérateur ternaire EL --%>
              ${c.disponibilite ? 'Oui' : 'Non'}
            </td>
            <td>
              <c:if test="${c.disponibilite and not empty sessionScope.userConnecte}">
                <a href="${pageContext.request.contextPath}/reservations?action=form&chambreId=${c.idChambre}">
                  Réserver
                </a>
              </c:if>
              <c:if test="${sessionScope.userConnecte.role == 'ADMIN'}">
                | <a href="${pageContext.request.contextPath}/chambres?action=form&id=${c.idChambre}&hotelId=${hotel.idHotel}">
                  Modifier
                </a>
                | <a href="${pageContext.request.contextPath}/chambres?action=supprimer&id=${c.idChambre}&hotelId=${hotel.idHotel}"
                     onclick="return confirm('Supprimer ?')">
                  Supprimer
                </a>
              </c:if>
            </td>
          </tr>
        </c:forEach>
      </table>
    </c:otherwise>
  </c:choose>

  <c:if test="${sessionScope.userConnecte.role == 'ADMIN'}">
    <a href="${pageContext.request.contextPath}/chambres?action=form&hotelId=${hotel.idHotel}"
       class="btn-primary">+ Ajouter une chambre</a>
  </c:if>

  <h2>Avis clients
    <a href="${pageContext.request.contextPath}/avis?hotelId=${hotel.idHotel}">
      Voir tous les avis
    </a>
  </h2>
</div>
</body>
</html>
