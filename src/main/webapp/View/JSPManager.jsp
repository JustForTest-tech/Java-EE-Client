<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="pojo.Site" %>
<%

    
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null || session.getAttribute("site") == null || userType == null || userType != 2 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }

    
    Integer matricule = (Integer) session.getAttribute("matricule");
    Site site = (Site) session.getAttribute("site");

    
    String matriculeString = (matricule != null) ? matricule.toString() : "Non défini";

    
    String siteName = (site != null) ? site.getCity() : "Site inconnu";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Bienvenue, Manager</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin-top: 50px;
        }
        h1 {
            color: #2c3e50;
        }
        .buttons {
            margin-top: 20px;
        }
        button {
            padding: 10px 20px;
            margin: 10px;
            font-size: 16px;
            cursor: pointer;
            background-color: #3498db;
            color: white;
            border: none;
            border-radius: 5px;
        }
        button:hover {
            background-color: #2980b9;
        }
    </style>
</head>
<body>
    <h1>Bonjour, Manager</h1>
    <p>Votre matricule est : <strong><%= matriculeString %></strong></p>
    <p>Vous êtes connecté sur le site : <strong><%= siteName %></strong></p>
    <div class="buttons">
        <form action="status.jsp" method="get">
            <button type="submit">Connaître le statut</button>
        </form>
        <form action="maintenance.jsp" method="get">
            <button type="submit">Vérifier la maintenance</button>
        </form>
    </div>
</body>
</html>