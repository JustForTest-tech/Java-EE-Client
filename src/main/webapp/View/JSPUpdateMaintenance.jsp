<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="pojo.Maintenance" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Rapport de Maintenance</title>
    <style type="text/css">
        
body {
    font-family: 'Arial', sans-serif;
    background-color: #f4f4f9;
    margin: 0;
    padding: 0;
}


.container {
    width: 80%;
    margin: 0 auto;
    padding: 20px;
    background-color: white;
    border-radius: 10px;
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}


h1 {
    text-align: center;
    color: #333;
    font-size: 32px;
    margin-bottom: 20px;
    font-weight: bold;
    border-bottom: 3px solid #4CAF50;
    padding-bottom: 10px;
}


form {
    display: flex;
    flex-direction: column;
    gap: 20px;
}


label {
    font-size: 18px;
    color: #333;
}


textarea, input[type="number"] {
    padding: 10px;
    font-size: 16px;
    border-radius: 8px;
    border: 1px solid #ccc;
    width: 100%;
    margin-top: 5px;
    box-sizing: border-box;
    background-color: #f9f9f9;
    resize: none; 
}


button {
    padding: 15px 25px;
    font-size: 18px;
    font-weight: bold;
    color: white;
    background-color: #4CAF50;
    border: none;
    border-radius: 5px;
    cursor: pointer;
    transition: background-color 0.3s ease;
}

button:hover {
    background-color: #45a049;
}


.error-message {
    color: red;
    font-size: 18px;
    text-align: center;
    margin-top: 20px;
}


.success-message {
    color: green;
    font-size: 18px;
    text-align: center;
    margin-top: 20px;
}
        
    </style>
</head>
<body>
<%
    
    session = request.getSession();
    if (session == null || (Integer)session.getAttribute("user") != 1 || (Boolean)session.getAttribute("isConnected") == false) {
        response.sendRedirect("View/Authentification.jsp"); 
        return;
    }
%>
    <div class="container">
        <h1>Rapport de Maintenance</h1>

        <%
            Maintenance maintenance = (Maintenance) request.getAttribute("maintenance");
            if (maintenance != null) {
        %>
        <form action="FinishMaintenanceServlet" method="post">
            <input type="hidden" name="maintenanceId" value="<%= maintenance.getIdMaintenance() %>">
            <label for="rapport">Rapport :</label>
            <textarea name="rapport" id="rapport" rows="6" cols="50" required></textarea>

            <label for="duration">Durée (en heures) :</label>
            <input type="number" name="duration" id="duration" min="1" required>

            <button type="submit">Mettre à jour et Terminer</button>
        </form>
        <%
            } else {
        %>
        <div class="error-message">
            <p>Maintenance non trouvée.</p>
        </div>
        <%
            }
        %>
    </div>
</body>
</html>
