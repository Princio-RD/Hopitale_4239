<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Hopitale - Connexion</title></head>
<body>
    <h1>Connexion administrateur</h1>

    <p style="color:red;">${error}</p>
    <p style="color:green;">${message}</p>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <p>Telephone : <input type="text" name="telephone" required/></p>
        <p>Mot de passe : <input type="password" name="mdp" required/></p>
        <p><button type="submit">Se connecter</button></p>
    </form>
</body>
</html>
