<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Hopitale - Patients</title></head>
<body>
    <h1>Liste des patients</h1>

    <p>Connecte : ${nom}</p>
    <p style="color:red;">${error}</p>
    <p style="color:green;">${message}</p>

    <p>
        <a href="${pageContext.request.contextPath}/patients/new">Ajouter un patient</a> |
        <a href="${pageContext.request.contextPath}/logout">Se deconnecter</a>
    </p>

    <table border="1" cellpadding="5">
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prenom</th>
            <th>Adresse</th>
            <th>Genre</th>
            <th>Telephone</th>
            <th>Role</th>
            <th>Actions</th>
        </tr>
        <c:forEach var="p" items="${patients}">
            <tr>
                <td>${p.idPatient}</td>
                <td>${p.nom}</td>
                <td>${p.prenom}</td>
                <td>${p.adresse}</td>
                <td>${p.genre}</td>
                <td>${p.telephone}</td>
                <td>${p.role}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/patients/edit?id=${p.idPatient}">Modifier</a> |
                    <a href="${pageContext.request.contextPath}/patients/delete?id=${p.idPatient}"
                       onclick="return confirm('Supprimer ce patient ?');">Supprimer</a>
                </td>
            </tr>
        </c:forEach>
    </table>

    <c:if test="${empty patients}">
        <p>Aucun patient enregistre.</p>
    </c:if>
</body>
</html>
