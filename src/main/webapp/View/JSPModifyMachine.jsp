<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, pojo.*, enums.*" %>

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
   <meta charset="UTF-8">
   <title>Modifier une Machine</title>
   <style>
       .form-group { margin-bottom: 15px; }
       label { display: block; margin-bottom: 5px; }
       select { width: 200px; padding: 5px; }
       button {
           padding: 10px 20px;
           background-color: #4CAF50;
           color: white;
           border: none;
           cursor: pointer;
       }
       button:hover { background-color: #45a049; }
   </style>
</head>
<body>
   <h1>Modifier une Machine</h1>

   <form action="<%= request.getContextPath() %>/machine" method="post">
       <input type="hidden" name="action" value="edit">

       
       <div class="form-group">
           <label for="machine">Choisir une machine :</label>
           <select name="machineId" id="machine" required>
               <% 
               List<Machine> machines = (List<Machine>)request.getAttribute("machines");
               Machine selectedMachine = (Machine)request.getAttribute("selectedMachine");
               if(machines != null) {
                   for(Machine machine : machines) {
               %>
                   <option value="<%= machine.getId_machine() %>" 
                           <%= (selectedMachine != null && machine.getId_machine() == selectedMachine.getId_machine()) ? "selected" : "" %>>
                       <%= machine.getTypeMachine() %> - <%= machine.getStatus() %>
                   </option>
               <% 
                   }
               }
               %>
           </select>
       </div>

       
       <div class="form-group">
           <label for="status">Sélectionner le statut :</label>
           <select name="status" id="status" required>
               <% 
               for(OperatingStatus status : OperatingStatus.values()) {
               %>
                   <option value="<%= status %>"
                           <%= (selectedMachine != null && status == selectedMachine.getStatus()) ? "selected" : "" %>>
                       <%= status %>
                   </option>
               <% 
               }
               %>
           </select>
       </div>

       
       <div class="form-group">
           <label for="type">Sélectionner le type de machine :</label>
           <select name="type" id="type" required>
               <% 
               for(MachineType type : MachineType.values()) {
               %>
                   <option value="<%= type %>"
                           <%= (selectedMachine != null && type == selectedMachine.getTypeMachine()) ? "selected" : "" %>>
                       <%= type %>
                   </option>
               <% 
               }
               %>
           </select>
       </div>

       
       <div class="form-group">
           <label for="zone">Zone et Site :</label>
           <select name="zone" id="zone" required>
               <% 
               List<Zone> zones = (List<Zone>)request.getAttribute("zones");
               if(zones != null) {
                   for(Zone zone : zones) {
               %>
                   <option value="<%= zone.getIdZone() %>"
                           <%= (selectedMachine != null && selectedMachine.getZones() != null && 
                               !selectedMachine.getZones().isEmpty() && 
                               selectedMachine.getZones().get(0).getIdZone() == zone.getIdZone()) ? "selected" : "" %>>
                       <% 
                       if(zone.getSite() != null) {
                           out.print("Site : " + zone.getSite().getCity() + " - ");
                       }
                       out.print("Zone : " + zone.getLetter() + " (" + zone.getCode() + ")");
                       %>
                   </option>
               <% 
                   }
               }
               %>
           </select>
       </div>

       <button type="submit">Mettre à jour la machine</button>
   </form>

   <a href="<%= request.getContextPath() %>/machine">Retour à la liste</a>
</body>
</html>