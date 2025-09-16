<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.HttpSession" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Service Achat</title>
    <style>
        body {
            font-family: Arial, sans-serif;
        }
        .container {
            text-align: center;
            margin-top: 50px;
        }
        .button {
            display: inline-block;
            padding: 10px 20px;
            font-size: 16px;
            color: white;
            background-color: #007BFF;
            text-decoration: none;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }
        .button:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

<%
    
    session = request.getSession();
    if (session == null || (Integer)session.getAttribute("user") != 3 || (Boolean)session.getAttribute("isConnected") == false) {
        response.sendRedirect("View/Authentification.jsp"); 
        return;
    }
%>

<div class="container">
    <h1>Bienvenue au service achat</h1>
    <p>Connecté en tant que : <%= session.getAttribute("matricule") %></p>

    
    <form action="/ClientProject/Maintenances" method="get">
        <button type="submit" class="button">Voir historique maintenance</button>
    </form>
</div>

</body>
</html>
