<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<%@ page import="enums.*" %>
<%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null|| session.getAttribute("site") == null || userType == null || userType != 1 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<!DOCTYPE html>

<html>
<head>
    <title>Ajouter une Machine</title>
    <style>
        .form-group {
            margin-bottom: 15px;
        }
        label {
            display: block;
            margin-bottom: 5px;
        }
        select {
            width: 200px;
            padding: 5px;
        }
        button {
            padding: 10px 20px;
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
        }
        button:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <h1>Ajouter une nouvelle machine</h1>

    <form action="<%= request.getContextPath() %>/machine" method="post">
        <input type="hidden" name="action" value="add">

        
        <div class="form-group">
            <label for="status">Status de la machine :</label>
            <select name="status" id="status" required>
    <% 
        OperatingStatus[] maintenanceStatuses = 
            (OperatingStatus[]) request.getAttribute("maintenanceStatuses");
        if (maintenanceStatuses != null) {
            for (OperatingStatus status : maintenanceStatuses) {
    %>
                <option value="<%= status.name() %>"><%= status.name() %></option>
    <% 
            }
        }
    %>
</select>
        </div>

        
        <div class="form-group">
            <label for="type">Type de machine :</label>
            <select name="type" id="type" required>
    <% 
        MachineType[] machineTypes = 
            (MachineType[]) request.getAttribute("machineTypes");
        if (machineTypes != null) {
            for (MachineType type : machineTypes) {
    %>
                <option value="<%= type.name() %>"><%= type.name() %></option>
    <% 
            }
        }
    %>
</select>
            
        </div>

        
        <div class="form-group">
            <label for="zone">Zone et Site :</label>
            <select name="zone" id="zone" required>
                <% 
                    List<Zone> zones = (List<Zone>) request.getAttribute("zones");
                    if (zones != null) {
                        for (Zone zone : zones) {
                %>
                            <option value="<%= zone.getIdZone() %>">
                                <%
                                    if (zone.getSite() != null) {
                                %>
                                    Site : <%= zone.getSite().getCity() %> - Zone : <%= zone.getLetter() %> (<%= zone.getCode() %>)
                                <% 
                                    } else {
                                %>
                                    Zone : <%= zone.getLetter() %> (<%= zone.getCode() %>) - Aucun site associé
                                <% 
                                    }
                                %>
                            </option>
                <% 
                        }
                    }
                %>
            </select>
        </div>

        <button type="submit">Ajouter la machine</button>
    </form>

    <a href="<%= request.getContextPath() %>/machine">Retour à la liste</a>
</body>
</html>
