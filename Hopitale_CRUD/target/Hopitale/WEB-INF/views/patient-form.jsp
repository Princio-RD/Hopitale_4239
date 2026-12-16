<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>Hopitale - Patient</title></head>
<body>
    <h1>
        <c:choose>
            <c:when test="${mode eq 'edit'}">Modifier un patient</c:when>
            <c:otherwise>Ajouter un patient</c:otherwise>
        </c:choose>
    </h1>

    <form action="${pageContext.request.contextPath}/patients/save" method="post">
        <input type="hidden" name="patient.idPatient" value="${patient.idPatient}"/>
        <input type="hidden" name="patient.idPersonne" value="${patient.idPersonne}"/>

        <p>Nom : <input type="text" name="patient.nom" value="${patient.nom}" required/></p>
        <p>Prenom : <input type="text" name="patient.prenom" value="${patient.prenom}"/></p>
        <p>Adresse : <input type="text" name="patient.adresse" value="${patient.adresse}"/></p>
        <p>Genre :
            <select name="patient.genre">
                <option value="homme" ${patient.genre eq 'homme' ? 'selected' : ''}>homme</option>
                <option value="femme" ${patient.genre eq 'femme' ? 'selected' : ''}>femme</option>
            </select>
        </p>
        <p>Telephone : <input type="text" name="patient.telephone" value="${patient.telephone}" required/></p>
        <p>Mot de passe : <input type="text" name="patient.mdp" value="${patient.mdp}" required/></p>

        <p><button type="submit">Enregistrer</button></p>
    </form>

    <p><a href="${pageContext.request.contextPath}/patients">Retour a la liste</a></p>
</body>
</html>
