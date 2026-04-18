<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Inscription — Agence de Voyage</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <style>
        body { font-family: Arial, sans-serif; background: #f2f2f2; display: flex; justify-content: center; align-items: center; min-height: 100vh; margin: 0; padding: 20px; }
        .auth-container { background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); width: 450px; max-width: 100%; }
        h1 { margin-bottom: 10px; color: #333; text-align: center; }
        h2 { margin-bottom: 20px; color: #555; text-align: center; }
        label { display: block; margin-bottom: 10px; text-align: left; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; margin-bottom: 15px; border: 1px solid #ccc; border-radius: 4px; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background: #c0521a; color: #fff; border: none; border-radius: 4px; cursor: pointer; font-size: 16px; }
        button:hover { background: #8b3d10; }
        .erreur { color: red; margin-bottom: 15px; text-align: center; }
        .lien-connexion { text-align: center; margin-top: 15px; }
        .lien-connexion a { color: #c0521a; text-decoration: none; }
        .lien-connexion a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<div class="auth-container">
    <h1>Agence de Voyage</h1>
    <h2>Inscription</h2>

    <c:if test="${not empty erreur}">
        <p class="erreur">${erreur}</p>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/register">
        <label>Nom :
            <input type="text" name="nom" required />
        </label>

        <label>Prénom :
            <input type="text" name="prenom" required />
        </label>

        <label>Email :
            <input type="email" name="email" required />
        </label>

        <label>Mot de passe :
            <input type="password" name="motPasse" required />
        </label>

        <label>Adresse :
            <input type="text" name="adresse" />
        </label>

        <label>Téléphone :
            <input type="text" name="phone" />
        </label>

        <button type="submit">S'inscrire</button>
    </form>

    <div class="lien-connexion">
        <a href="${pageContext.request.contextPath}/auth">Déjà un compte ? Se connecter</a>
    </div>
</div>
</body>
</html>