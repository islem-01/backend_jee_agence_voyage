<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>Avis — ${hotel.nomHotel}</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
  <style>
    .rating-stars {
      color: #C6A43F;
      font-size: 1.2rem;
    }
    .note-moyenne {
      background: linear-gradient(135deg, #0B2B4A, #1a4a6f);
      color: white;
      padding: 1rem;
      border-radius: 20px;
      display: inline-block;
      margin-bottom: 1.5rem;
    }
  </style>
</head>
<body>
<%@ include file="navbar.jsp" %>
<div class="container">
  <a href="${pageContext.request.contextPath}/hotels?action=detail&id=${hotel.idHotel}" class="btn-secondary">
    ← Retour à l'hôtel
  </a>

  <h1>Avis sur ${hotel.nomHotel}</h1>
  <div class="note-moyenne">
    <i class="fas fa-star"></i> Note moyenne : <strong>${moyenne} / 5</strong>
  </div>

  <c:forEach items="${avis}" var="a">
    <div class="avis-card">
      <div style="display: flex; justify-content: space-between; margin-bottom: 0.5rem;">
        <strong><i class="fas fa-user-circle"></i> ${a.client.prenom} ${a.client.nom}</strong>
        <span style="color: #7f8c8d;">
          <i class="fas fa-calendar-alt"></i> <fmt:formatDate value="${a.dateAvis}" pattern="dd/MM/yyyy"/>
        </span>
      </div>
      <c:if test="${a['class'].simpleName == 'Note'}">
        <div class="rating-stars">
          <c:forEach var="i" begin="1" end="${a.valeur}">★</c:forEach>
          <c:forEach var="i" begin="${a.valeur+1}" end="5">☆</c:forEach>
        </div>
      </c:if>
      <c:if test="${a['class'].simpleName == 'Commentaire'}">
        <p><i class="fas fa-comment"></i> ${a.texte}</p>
      </c:if>
    </div>
  </c:forEach>

  <c:if test="${not empty sessionScope.userConnecte}">
    <h2><i class="fas fa-pen"></i> Laisser un avis</h2>
    <form action="${pageContext.request.contextPath}/avis" method="post" class="form-card">
      <input type="hidden" name="hotelId" value="${hotel.idHotel}"/>

      <label>Type d'avis :</label>
      <select name="type" onchange="toggleForm(this.value)" style="margin-bottom: 1rem;">
        <option value="note">⭐ Note</option>
        <option value="commentaire">💬 Commentaire</option>
      </select>

      <div id="noteDiv">
        <label>Votre note (1-5) :</label>
        <input type="number" name="valeur" min="1" max="5" value="5"/>
      </div>

      <div id="commDiv" style="display:none">
        <label>Votre commentaire :</label>
        <textarea name="texte" rows="4" placeholder="Partagez votre expérience..."></textarea>
      </div>

      <button type="submit"><i class="fas fa-paper-plane"></i> Envoyer</button>
    </form>

    <script>
      function toggleForm(v) {
        document.getElementById('noteDiv').style.display = v === 'note' ? 'block' : 'none';
        document.getElementById('commDiv').style.display = v === 'commentaire' ? 'block' : 'none';
      }
    </script>
  </c:if>
</div>
</body>
</html>