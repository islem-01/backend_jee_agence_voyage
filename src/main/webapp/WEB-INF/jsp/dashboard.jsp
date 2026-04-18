<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Dashboard Admin - VoyagePro</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="container">
  <h1><i class="fas fa-tachometer-alt"></i> Tableau de bord — ${appName}</h1>

  <div class="stat-grid">
    <div class="stat-card">
      <i class="fas fa-hotel" style="font-size: 2rem; color: #C6A43F;"></i>
      <p class="stat-label">Hôtels</p>
      <p class="stat-value">${totalHotels}</p>
    </div>
    <div class="stat-card">
      <i class="fas fa-users" style="font-size: 2rem; color: #C6A43F;"></i>
      <p class="stat-label">Utilisateurs</p>
      <p class="stat-value">${totalUsers}</p>
    </div>
    <div class="stat-card">
      <i class="fas fa-ticket-alt" style="font-size: 2rem; color: #C6A43F;"></i>
      <p class="stat-label">Réservations</p>
      <p class="stat-value">${totalReservs}</p>
    </div>
  </div>

  <div style="display: flex; gap: 1rem; margin: 2rem 0;">
    <a href="${pageContext.request.contextPath}/hotels" class="btn-primary">
      <i class="fas fa-plus"></i> Gérer les hôtels
    </a>
    <a href="${pageContext.request.contextPath}/reservations" class="btn-primary">
      <i class="fas fa-list"></i> Gérer les réservations
    </a>
  </div>

  <h2><i class="fas fa-building"></i> Derniers hôtels enregistrés</h2>
  <div class="hotel-grid">
    <c:forEach items="${hotels}" var="h">
      <div class="hotel-card">
        <h2>${h.nomHotel}</h2>
        <p><i class="fas fa-map-marker-alt"></i> ${h.ville}</p>
        <p>
          <i class="fas fa-star" style="color: #C6A43F;"></i>
          <c:forEach var="i" begin="1" end="${h.categorie}">★</c:forEach>
        </p>
        <p><i class="fas fa-bed"></i> ${h.chambres.size()} chambres</p>
        <div class="actions">
          <a href="${pageContext.request.contextPath}/hotels?action=detail&id=${h.idHotel}">
            <i class="fas fa-eye"></i> Voir
          </a>
        </div>
      </div>
    </c:forEach>
  </div>
</div>
</body>
</html>