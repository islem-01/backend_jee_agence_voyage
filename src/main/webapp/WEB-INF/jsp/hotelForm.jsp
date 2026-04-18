<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8">
  <title>${empty hotel ? 'Ajouter' : 'Modifier'} un hôtel</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="navbar.jsp" %>

<div class="container">
  <h1>${empty hotel ? 'Ajouter un hôtel' : 'Modifier : '.concat(hotel.nomHotel)}</h1>

  <%-- Ch.2 : action POST vers la même Servlet /hotels --%>
  <form action="${pageContext.request.contextPath}/hotels" method="post" class="form-card">

    <%-- Champ caché pour l'id en mode modification --%>
    <c:if test="${not empty hotel}">
      <input type="hidden" name="idHotel" value="${hotel.idHotel}" />
    </c:if>

    <label>Nom de l'hôtel *
      <input type="text" name="nomHotel" value="${hotel.nomHotel}" required />
    </label>

    <label>Ville *
      <input type="text" name="ville" value="${hotel.ville}" required />
    </label>

    <label>Adresse
      <input type="text" name="adresse" value="${hotel.adresse}" />
    </label>

    <label>Catégorie (étoiles) *
      <select name="categorie" required>
        <c:forEach var="i" begin="1" end="5">
          <option value="${i}"
            <c:if test="${hotel.categorie == i}">selected</c:if>>${i} ★</option>
        </c:forEach>
      </select>
    </label>

    <label>Description
      <textarea name="description" rows="4">${hotel.description}</textarea>
    </label>

    <button type="submit" class="btn-primary">
      ${empty hotel ? 'Ajouter' : 'Enregistrer'}
    </button>
    <a href="${pageContext.request.contextPath}/hotels">Annuler</a>
  </form>
</div>
</body>
</html>
