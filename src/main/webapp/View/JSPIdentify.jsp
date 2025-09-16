<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<%@ page import="enums.*" %>
<%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null || session.getAttribute("site") == null||  userType == null || userType != 1 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Machines et Zones</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 8px;
            text-align: center;
        }
        th {
            background-color: #f4f4f4;
            font-weight: bold;
        }
        tr:nth-child(even) {
            background-color: #f9f9f9;
        }
        tr:hover {
            background-color: #f1f1f1;
        }
        .machine-title {
            margin-top: 20px;
            font-size: 20px;
            font-weight: bold;
            color: #333;
        }
    </style>
</head>
<body>
    <h1>Liste des Machines et leurs Zones</h1>

    
    <% 
        List<Machine> machineZoneList = (List<Machine>) request.getAttribute("machineZone");
        if (machineZoneList != null && !machineZoneList.isEmpty()) {
            for (Machine machine : machineZoneList) {
    %>
        <div class="machine-title">Machine ID: <%= machine.getId_machine() %></div>
        <table>
            <thead>
                <tr>
                    
                    <th>Lettre de la Zone</th>
                </tr>
            </thead>
            <tbody>
                <% 
                    List<Zone> zones = machine.getZones();
                    if (zones != null && !zones.isEmpty()) {
                        for (Zone zone : zones) {
                %>
                    <tr>
                        
                        <td><%= zone.getLetter() %></td>
                    </tr>
                <% 
                        }
                    }
                %>
            </tbody>
        </table>
    <% 
            }
        }
    %>
</body>
</html>
