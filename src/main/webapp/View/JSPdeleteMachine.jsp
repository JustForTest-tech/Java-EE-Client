<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<%@ page import="enums.*" %>
<%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null || session.getAttribute("site") == null || userType == null || userType != 1 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Supprimer une machine</title>
    <link rel="stylesheet" type="text/css" href="CSS/style.css">
</head>
<body>
    <h1>Supprimer une machine</h1>
    
    
    <% 
        List<Machine> machines = (List<Machine>) request.getAttribute("machines");
        if (machines != null && !machines.isEmpty()) {
    %>
        <table border="1">
            <tr>
                <th>ID Machine</th>
                <th>Status</th>
                <th>Type</th>
                <th>Action</th>
            </tr>
            <% 
                for (Machine machine : machines) {
            %>
                <tr>
                    <td><%= machine.getId_machine() %></td>
                    <td><%= machine.getStatus() %></td>
                    <td><%= machine.getTypeMachine() %></td>
                    <td>
                        <form action="<%= request.getContextPath() %>/machine" method="post">
                            <input type="hidden" name="action" value="delete" />
                            <input type="hidden" name="idMachine" value="<%= machine.getId_machine() %>" />
                            <button type="submit" onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette machine ?');">
                                Supprimer
                            </button>
                        </form>
                    </td>
                </tr>
            <% 
                }
            %>
        </table>
    <% 
        } else {
    %>
        <p>Aucune machine trouvée.</p>
    <% 
        }
    %>
    
    <p><a href="<%= request.getContextPath() %>/machine">Retour à la liste</a></p>
</body>
</html>
