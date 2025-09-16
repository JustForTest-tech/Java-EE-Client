<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>

<body>
<%
    
    session = request.getSession();
    if (session == null || (Integer)session.getAttribute("user") != 1 || (Boolean)session.getAttribute("isConnected") == false) {
        response.sendRedirect("View/Authentification.jsp"); 
        return;
    }
%>
    <div class="header">
        <div class="welcome">
            Bienvenue <%= session.getAttribute("matricule") != null ? session.getAttribute("matricule") : "Utilisateur" %>
        </div>
        <a href="logout" class="logout-btn">Déconnexion</a>
    </div>

    <div class="content">
        <h2>Tableau de bord</h2>
        <%
        if(session.getAttribute("isConnected") != null && (Boolean)session.getAttribute("isConnected")) {
        %>
            <p>Vous êtes connecté avec succès !</p>
            <form action="/ClientProject/AttributionsServlet" method="get">
                        
   <button type="submit">Voir mon(mes) attribution(s)</button>
</form>
 <form action="/ClientProject/machine" method="get">
                        
   <button type="submit">voir les machines</button>
</form>
        <%
        } else {
            response.sendRedirect("login.jsp");
        }
        %>
    </div>
</body>

</html>