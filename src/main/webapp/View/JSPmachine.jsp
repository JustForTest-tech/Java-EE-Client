<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null || session.getAttribute("site") == null || userType == null || userType != 1 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Gestion des machines</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
    <div class="container">
        <h1>Gestion des machines</h1>
        <form action="machine" method="get">
            <button type="submit" name="action" value="add" class="action-button">Ajouter des machines</button>
            <button type="submit" name="action" value="delete" class="action-button">Supprimer des machines</button>
            <button type="submit" name="action" value="edit" class="action-button">Modifier une machine</button>
           <button type="submit" name="action" value="Associer" class="action-button">Associer une machine a une zone</button>
           <button type="submit" name="action" value="Identify" class="action-button">Identifier Machine répartie sur plusieurs zones</button>
        </form>
        <form action="/ClientProject/AttributionsServlet" method="get">
                        
   <button type="submit">Voir mon(mes) attribution(s)</button>
</form>
    </div>
    
</body>
</html>
