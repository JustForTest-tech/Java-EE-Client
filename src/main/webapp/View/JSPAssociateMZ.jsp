<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<%@ page import="enums.*" %>
<%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null||  session.getAttribute("site") == null || userType == null || userType != 1 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Associer Machine et Zone</title>
    <style>
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
        }
        select {
            width: 300px;
            padding: 8px;
            margin-bottom: 10px;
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
    <h1>Associer une Machine à une Zone</h1>

    
    <form action="<%= request.getContextPath() %>/machine" method="post">
        
        <div class="form-group">
            <label for="machine">Sélectionner une machine :</label>
            <select name="machineId" id="machine" required>
                <% 
                    List<Machine> machines = (List<Machine>) request.getAttribute("machines");
                    if (machines != null) {
                        for (Machine machine : machines) {
                %>
                    <option value="<%= machine.getId_machine() %>">
                        Machine ID: <%= machine.getId_machine() %>, 
                        Type: <%= machine.getTypeMachine() %>, 
                        Statut: <%= machine.getStatus() %>
                    </option>
                <% 
                        }
                    } 
                %>
            </select>
        </div>

        
        <div class="form-group">
            <label for="zone">Sélectionner une zone :</label>
            <select name="zoneId" id="zone" required>
                <% 
                    List<Zone> zones = (List<Zone>) request.getAttribute("zones");
                    if (zones != null) {
                        for (Zone zone : zones) {
                %>
                    <option value="<%= zone.getIdZone() %>">
                        Zone Lettre: <%= zone.getLetter() %> (<%= zone.getCode() %>)
                        <% if (zone.getSite() != null) { %>
                            - Site: <%= zone.getSite().getCity() %>
                        <% } %>
                    </option>
                <% 
                        }
                    } 
                %>
            </select>
        </div>

        
        <button type="submit" name="action" value="Associer">Associer</button>
    </form>

    <br>
    <a href="<%= request.getContextPath() %>/machine">Retour à la liste</a>
</body>
</html>
