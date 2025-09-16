<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<%@ page import="enums.*" %>
<html>
<head>
    <title>Liste des Machines et Maintenances</title>
    <style>
        body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 0;
    background-color: #f8f9fa;
    color: #333;
}

h1 {
    text-align: center;
    color: #555;
    margin: 20px 0;
}

table {
    border-collapse: collapse;
    width: 90%;
    margin: 20px auto;
    background-color: #fff;
    box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
    border-radius: 8px;
    overflow: hidden;
}

th, td {
    padding: 12px 15px;
    text-align: left;
}

th {
    background-color: #007bff;
    color: #fff;
    font-weight: bold;
}

tr:nth-child(even) {
    background-color: #f2f2f2;
}

tr:hover {
    background-color: #e9ecef;
    transition: background-color 0.3s;
}

td {
    border-bottom: 1px solid #ddd;
}

td:first-child, th:first-child {
    border-left: none;
}

td:last-child, th:last-child {
    border-right: none;
}

p {
    text-align: center;
    font-size: 1.2em;
    color: #888;
    margin: 20px 0;
}

a {
    color: #007bff;
    text-decoration: none;
}

a:hover {
    text-decoration: underline;
}
        
    </style>
    <script>
        function confirmOrder(machineId) {
            alert('La commande pour la machine ID ' + machineId + ' a été lancée.');
        }
    </script>
</head>
<body>
<%
    
    session = request.getSession();
    if (session == null || (Integer)session.getAttribute("user") != 3 || (Boolean)session.getAttribute("isConnected") == false) {
        response.sendRedirect("View/Authentification.jsp"); 
        return;
    }
%>
<h1>Liste des Machines et Maintenances</h1>

<%
    
    List<Machine> machines = (List<Machine>) request.getAttribute("machines");

    if (machines != null && !machines.isEmpty()) {
%>
        <table>
            <thead>
                <tr>
                    <th>ID Machine</th>
                    <th>Statut</th>
                    <th>Type</th>
                    <th>Zones</th>
                    <th>Maintenances</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <% for (Machine machine : machines) { %>
                <tr>
                    <td><%= machine.getId_machine() %></td>
                    <td><%= machine.getStatus() %></td>
                    <td><%= machine.getTypeMachine() %></td>
                    <td>
                        <% 
                            if (machine.getZones() != null) {
                                for (Zone zone : machine.getZones()) {
                        %>
                            Zone: <%= zone.getLetter() %> (<%= zone.getCode() %>), Site: <%= zone.getSite().getCity() %><br>
                        <% 
                                }
                            } 
                        %>
                    </td>
                    <td>
                        <% 
                            if (machine.getMaintenances() != null) {
                                for (Maintenance maintenance : machine.getMaintenances()) {
                        %>
                            Maintenance ID: <%= maintenance.getIdMaintenance() %>, 
                            Status: <%= maintenance.getStatus() %>, 
                            Date: <%= maintenance.getDate() %>, 
                            Rapport: <%= maintenance.getRapport() %>, 
                            Durée: <%= maintenance.getDuration() %> heures<br>
                            Responsable: <%= maintenance.getManager().getName() %> (<%= maintenance.getManager().getMatricule() %>)<br>
                            Ouvriers: 
                            <% 
                                if (maintenance.getWorkers() != null) {
                                    for (Workers worker : maintenance.getWorkers()) {
                                        out.print(worker.getFirstName() + " " + worker.getName() + " (" + worker.getMatricule() + "), ");
                                    }
                                } 
                            %>
                            <br><br>
                        <% 
                                }
                            } else {
                        %>
                            Aucune maintenance
                        <% 
                            }
                        %>
                    </td>
                    <td>
                        
                        <button class="btn-order" onclick="confirmOrder(<%= machine.getId_machine() %>)">Commander</button>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
<% 
    } else {
%>
        <p>Aucune machine disponible.</p>
<% 
    } 
%>
</body>
</html>
