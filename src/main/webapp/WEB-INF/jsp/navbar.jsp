<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">

<nav class="navbar">
  <a href="${pageContext.request.contextPath}/hotels" class="brand">
    <i class="fas fa-plane-departure"></i> VoyagePro
  </a>
  <div class="nav-links">
    <a href="${pageContext.request.contextPath}/hotels"><i class="fas fa-hotel"></i> Hôtels</a>

    <c:choose>
      <c:when test="${not empty sessionScope.userConnecte}">
        <a href="${pageContext.request.contextPath}/reservations"><i class="fas fa-calendar-check"></i> Réservations</a>
        <c:if test="${sessionScope.userConnecte.role == 'ADMIN'}">
          <a href="${pageContext.request.contextPath}/dashboard"><i class="fas fa-chart-line"></i> Dashboard</a>
        </c:if>
        <span><i class="fas fa-user-circle"></i> ${sessionScope.userConnecte.prenom}</span>
        <a href="${pageContext.request.contextPath}/auth?action=logout"><i class="fas fa-sign-out-alt"></i> Déconnexion</a>
      </c:when>
      <c:otherwise>
        <a href="${pageContext.request.contextPath}/auth"><i class="fas fa-key"></i> Connexion</a>
      </c:otherwise>
    </c:choose>
  </div>
</nav>