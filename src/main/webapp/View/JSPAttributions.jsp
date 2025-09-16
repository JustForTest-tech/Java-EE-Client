<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Attributions des Maintenances</title>
    <link rel="stylesheet" href="styles.css">
    <style type="text/css">
    
body {
    font-family: Arial, sans-serif;
    margin: 0;
    padding: 0;
    background-color: #f4f4f9;
}


h1 {
    text-align: center;
    color: #333;
    padding: 20px;
    background-color: #4CAF50;
    color: white;
    margin-bottom: 30px;
}


table {
    width: 90%;
    margin: 0 auto;
    border-collapse: collapse;
    box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
    background-color: white;
}


th {
    background-color: #4CAF50;
    color: white;
    padding: 12px;
    text-align: left;
}


td {
    padding: 12px;
    text-align: left;
    border-bottom: 1px solid #ddd;
}


tr:nth-child(even) {
    background-color: #f9f9f9;
}

tr:hover {
    background-color: #f1f1f1;
}


@media (max-width: 768px) {
    table {
        width: 100%;
    }

    th, td {
        font-size: 14px;
    }
}


td:last-child {
    white-space: normal;
    word-wrap: break-word;
}


h1, table {
    margin: 20px;
}

button[type="submit"] {
    background-color: #4CAF50; 
    color: white; 
    border: none; 
    padding: 10px 20px; 
    font-size: 14px; 
    cursor: pointer; 
    border-radius: 5px; 
    transition: background-color 0.3s ease, transform 0.3s ease; 
}


button[type="submit"]:hover {
    background-color: #45a049; 
    transform: translateY(-2px); 
}


button[type="submit"]:active {
    transform: translateY(0); 
}


button[type="submit"]:focus {
    outline: none; 
    box-shadow: 0 0 5px 2px rgba(76, 175, 80, 0.6); 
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

    <h1>Liste de vos maintenance(s)</h1>
    <%
        String successMessage = (String) request.getAttribute("successMessage");
        if (successMessage != null) {
    %>
    <div class="success-message">
        <p><%= successMessage %></p>
    </div>
    <%
        }
    %>

    <table border="1">
        <thead>
            <tr>
                <th>ID Maintenance</th>
                <th>Status</th>
                <th>Date</th>
                <th>Machine</th>
                <th>Manager</th>
                <th>Ouvriers</th>
                <th>Site</th>
                <th>zone</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <% 
                List<Maintenance> maintenances = (List<Maintenance>) request.getAttribute("maintenances");
                if (maintenances != null) {  // Vérification si maintenances est non-null
                    for (Maintenance maintenance : maintenances) {
                        List<Workers> workers = maintenance.getWorkers();
                        StringBuilder workersNames = new StringBuilder();
                        
                        for (Workers worker : workers) {
                            if (workersNames.length() > 0) {
                                workersNames.append(", "); 
                            }
                            workersNames.append(worker.getFirstName()).append(" ").append(worker.getName());
                        }
            %>
            <tr>
                <td><%= maintenance.getIdMaintenance() %></td>
                <td><%= maintenance.getStatus() %></td>
                <td><%= maintenance.getDate() %></td>
                <td><%= maintenance.getMachine().getTypeMachine() %></td>
                <td><%= maintenance.getManager().getFirstName() + " " + maintenance.getManager().getName() %></td>
                <td><%= workersNames.toString() %></td>
                <td><%= maintenance.getMachine().getSite().getCity() %></td>
                <td>
                    <% 
                        List<Zone> zones = maintenance.getMachine().getZones();
                        StringBuilder zonesDisplay = new StringBuilder();
                        
                        for (Zone zone : zones) {
                            if (zonesDisplay.length() > 0) {
                                zonesDisplay.append(", "); 
                            }
                            zonesDisplay.append("[").append(zone.getLetter()).append(" - ").append(zone.getCode()).append("]");
                        }
                    %>
                    <%= zonesDisplay.toString() %>
                </td>
                <td>
                    <form action="FinishMaintenanceServlet" method="get">
                        <input type="hidden" name="maintenanceId" value="<%= maintenance.getIdMaintenance() %>">
                        <button type="submit">Terminer Maintenance</button>
                    </form>
                </td>
            </tr>
            <% 
                    }
                } else {
            %>
            <tr>
                <td colspan="9">Aucune maintenance à afficher.</td>
            </tr>
            <% 
                }
            %>
        </tbody>
    </table>

</body>
</html>
