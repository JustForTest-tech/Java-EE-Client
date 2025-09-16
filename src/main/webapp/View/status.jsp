<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pojo.Machine" %>
<%@ page import="pojo.Site" %>
<%@ page import="enums.OperatingStatus" %>
<%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null || session.getAttribute("site") == null || userType == null || userType != 2 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<%
    if (session == null || session.getAttribute("isConnected") == null) {
        
        response.sendRedirect("login.jsp");
        return;
    }

    
    Site site = (Site) session.getAttribute("site");

    
    if (site == null) {
        out.println("<h2>Erreur : Aucun site trouvé dans la session.</h2>");
        return;
    }

    
    List<Machine> machines = site.getMachines();

    
    if (machines == null || machines.isEmpty()) {
        out.println("<h2>Aucune machine n'est disponible pour ce site.</h2>");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Statut des Machines</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        h1 {
            color: #2c3e50;
            text-align: center;
        }
        table {
            width: 80%;
            margin: 0 auto;
            border-collapse: collapse;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: left;
        }
        th {
            background-color: #3498db;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        tr:hover {
            background-color: #ddd;
        }
        .intervention-button {
            background-color: #e74c3c;
            color: white;
            border: none;
            padding: 8px 12px;
            cursor: pointer;
            text-decoration: none;
            font-size: 14px;
        }
        .intervention-button:hover {
            background-color: #c0392b;
        }
    </style>
</head>
<body>
    <h1>Statut des Machines - Site : <%= site.getCity() %></h1>
    <table>
        <thead>
            <tr>
                <th>ID de la Machine</th>
                <th>Type</th>
                <th>Statut</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <% for (Machine machine : machines) { %>
            <tr>
                <td><%= machine.getId_machine() %></td>
                <td><%= machine.getTypeMachine() %></td>
                <td><%= machine.getStatus() %></td>
                <td>
                    <% if (machine.getStatus().equals(OperatingStatus.maintenanceRequired)) { %>
                        <form action="DemandeMaintenance.jsp" method="get">
                            <input type="hidden" name="machineId" value="<%= machine.getId_machine() %>">
                            <button type="submit" class="intervention-button">Vérifier la maintenance</button>
                        </form>
                    <% } else { %>
                        -
                    <% } %>
                </td>
            </tr>
            <% } %>
        </tbody>
    </table>
</body>
</html>