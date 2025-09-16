<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="pojo.*" %>
<%@ page import="pojo.Maintenance" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.util.ArrayList" %>
<%
    // Verif si l'user est co
    session = request.getSession(false);
    Integer userType = (Integer) session.getAttribute("user");
    if (session == null || session.getAttribute("site") == null ||  userType == null || userType != 2 ) {
        response.sendRedirect("Authentification.jsp");
        return; 
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Maintenance List</title>
</head>
<body>

<% 
    
    session = request.getSession();
    Site site = (Site) session.getAttribute("site"); 
    
    if (site != null) {
        
        int userId = site.getIdSite(); 

      
        List<Maintenance> maintenances = Maintenance.GetMaintenanceByUserID(site.getMaintenanceManagers().get(0).getIdUser());

        
        if (maintenances != null && !maintenances.isEmpty()) {
            out.println("<h3>Liste des Maintenances :</h3>");
            out.println("<table border='1'>");
            out.println("<tr><th>ID Maintenance</th><th>Status</th><th>Date</th><th>Report</th><th>Actions</th></tr>");
            for (Maintenance maintenance : maintenances) {
                out.println("<tr>");
                out.println("<td>" + maintenance.getIdMaintenance() + "</td>");
                out.println("<td>" + maintenance.getStatus() + "</td>");
                out.println("<td>" + maintenance.getDate() + "</td>");
                out.println("<td>" + maintenance.getRapport() + "</td>");
                out.println("<td>");
                
                out.println("<form action='' method='post' style='display:inline;'>");
                out.println("<input type='hidden' name='action' value='accept' />");
                out.println("<input type='hidden' name='maintenanceId' value='" + maintenance.getIdMaintenance() + "' />");
                out.println("<input type='submit' value='Accepter' />");
                out.println("</form>");
                out.println("<form action='' method='post' style='display:inline;'>");
                out.println("<input type='hidden' name='action' value='refuse' />");
                out.println("<input type='hidden' name='maintenanceId' value='" + maintenance.getIdMaintenance() + "' />");
                out.println("<input type='submit' value='Refuser' />");
                out.println("</form>");
                out.println("</td>");
                out.println("</tr>");
            }
            out.println("</table>");
        } else {
            out.println("<p>Aucune maintenance trouvée.</p>");
        }
    } else {
        out.println("<p>Site non trouvé dans la session.</p>");
    }

    
    String action = request.getParameter("action");
    String maintenanceIdStr = request.getParameter("maintenanceId");
    if (action != null && maintenanceIdStr != null) {
        int maintenanceId = Integer.parseInt(maintenanceIdStr);

        boolean result;
        if ("accept".equals(action)) {
            result = Maintenance.updateStatus(maintenanceId, "validated");
        } else if ("refuse".equals(action)) {
            result = Maintenance.updateStatus(maintenanceId, "inProgress");
        } else {
            result = false;
        }

        if (result) {
            out.println("<p>Statut de la maintenance mis à jour avec succès !</p>");
        } else {
            out.println("<p>Échec de la mise à jour du statut de la maintenance.</p>");
        }
    }
%>

</body>
</html>