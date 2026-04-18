<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion — Agence de Voyage</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/CSS/style.css">
    <style>
        /* Style rapide si tu n'as pas encore CSS complet */
        body { font-family: Arial, sans-serif; background: #f2f2f2; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
        .auth-container { background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); width: 350px; text-align: center; }
        h1 { margin-bottom: 10px; color: #333; }
        h2 { margin-bottom: 20px; color: #555; }
        label { display: block; margin-bottom: 10px; text-align: left; }
        input { width: 100%; padding: 8px; margin-top: 5px; margin-bottom: 15px; border: 1px solid #ccc; border-radius: 4px; }
        button { width: 100%; padding: 10px; background: #007bff; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background: #0056b3; }
        .erreur { color: red; margin-bottom: 15px; }
        a { color: #007bff; text-decoration: none; font-size: 0.9em; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<div class="auth-container">
    <h1>Agence de Voyage</h1>
    <h2>Connexion</h2>

    <!-- Affichage de l'erreur si existante -->
    <c:if test="${not empty erreur}">
        <p class="erreur">${erreur}</p>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/auth">
        <label>Email :
            <input type="email" name="email" placeholder="exemple@mail.com" required />
        </label>

        <label>Mot de passe :
            <input type="password" name="motPasse" placeholder="••••••••" required />
        </label>

        <button type="submit">Se connecter</button>
    </form>

    <p><a href="${pageContext.request.contextPath}/register">Pas de compte ? S'inscrire</a></p>
</div>
</body>
</html>