<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Nos hôtels - VoyagePro</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="container">
  <h1><i class="fas fa-hotel"></i> Nos hôtels</h1>

  <form action="${pageContext.request.contextPath}/hotels" method="get" class="search-form">
    <input type="text" name="ville" placeholder="📍 Ville..." value="${param.ville}">
    <select name="categorie">
      <option value="">⭐ Toutes catégories</option>
      <c:forEach var="i" begin="1" end="5">
        <option value="${i}" ${param.categorie == i ? 'selected' : ''}>${i} étoile(s)</option>
      </c:forEach>
    </select>
    <button type="submit"><i class="fas fa-search"></i> Rechercher</button>
  </form>

  <c:if test="${sessionScope.userConnecte.role == 'ADMIN'}">
    <a href="${pageContext.request.contextPath}/hotels?action=form" class="btn-primary" style="margin-bottom: 1rem; display: inline-block;">
      <i class="fas fa-plus"></i> Ajouter un hôtel
    </a>
  </c:if>

  <div class="hotel-grid">
    <c:forEach items="${hotels}" var="hotel">
      <div class="hotel-card">
        <h2>
          <a href="${pageContext.request.contextPath}/hotels?action=detail&id=${hotel.idHotel}">
            ${hotel.nomHotel}
          </a>
        </h2>
        <p><i class="fas fa-map-marker-alt"></i> ${hotel.ville}</p>
        <p>
          <i class="fas fa-star" style="color: #C6A43F;"></i>
          <c:forEach var="i" begin="1" end="${hotel.categorie}">★</c:forEach>
        </p>
        <p>${hotel.description}</p>

        <c:if test="${sessionScope.userConnecte.role == 'ADMIN'}">
          <div class="actions">
            <a href="${pageContext.request.contextPath}/hotels?action=form&id=${hotel.idHotel}">
              <i class="fas fa-edit"></i> Modifier
            </a>
            |
            <a href="${pageContext.request.contextPath}/hotels?action=supprimer&id=${hotel.idHotel}"
               onclick="return confirm('Supprimer cet hôtel ?')" style="color: #e74c3c;">
              <i class="fas fa-trash"></i> Supprimer
            </a>
          </div>
        </c:if>
      </div>
    </c:forEach>
  </div>

  <c:if test="${empty hotels}">
    <div style="text-align: center; padding: 3rem; background: white; border-radius: 24px;">
      <i class="fas fa-search" style="font-size: 3rem; color: #C6A43F;"></i>
      <p>Aucun hôtel trouvé.</p>
    </div>
  </c:if>
</div>
</body>
</html>