<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="pojo.*" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%
    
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
   <title>Machine Details</title>
   <style>
       body {
           font-family: Arial, sans-serif;
           margin: 0;
           padding: 0;
           background-color: #f4f4f9;
           color: #333;
       }

       h2 {
           text-align: center;
           margin-top: 20px;
           color: #2c3e50;
       }

       form {
           width: 80%;
           max-width: 800px;
           margin: 20px auto;
           padding: 20px;
           background-color: #ffffff;
           border-radius: 8px;
           box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
       }

       label {
           display: block;
           font-weight: bold;
           margin-bottom: 8px;
           color: #34495e;
       }

       input[type="date"],
       select {
           width: 100%;
           padding: 8px;
           margin-bottom: 20px;
           border: 1px solid #ccc;
           border-radius: 4px;
           box-sizing: border-box;
       }

       button {
           background-color: #3498db;
           color: #fff;
           padding: 10px 15px;
           border: none;
           border-radius: 4px;
           cursor: pointer;
           font-size: 14px;
       }

       button:hover {
           background-color: #2980b9;
       }
       table {
           width: 100%;
           margin-top: 20px;
           border-collapse: collapse;
           background-color: #ffffff;
       }

       th, td {
           padding: 10px;
           border: 1px solid #ddd;
           text-align: left;
       }

       th {
           background-color: #2c3e50;
           color: #ffffff;
       }

       td {
           background-color: #f9f9f9;
       }


       #selectedWorkersInputs {
           margin-top: 10px;
       }
   </style>
</head>
<body>
   <h2>Machine ID: <%= request.getParameter("machineId") %></h2>

   <%
       session = request.getSession();
       Site site = (Site) session.getAttribute("site");
   %>

   <form method="post">
       <label for="date">Date:</label>
       <input type="date" id="date" name="date" required><br><br>

       <label for="workers">Select workers:</label>
       <select id="workers" name="selectedWorkers" multiple size="5">
           <% 
           if (site != null) {
               List<Workers> workersList = site.getWorkers();
               if (workersList != null && !workersList.isEmpty()) {
                   for (Workers worker : workersList) {
           %>
                       <option value="<%= worker.getIdUser() %>">
                           <%= worker.getFirstName() + " " + worker.getName() %>
                       </option>
           <% 
                   }
               }
           }
           %>
       </select><br><br>

       <button type="button" onclick="addSelectedWorkers()">Add Selected Workers</button>

       <h3>Selected Workers:</h3>
       <table id="selectedWorkersTable">
           <tr>
               <th>ID</th>
               <th>Name</th>
           </tr>
       </table>

       <div id="selectedWorkersInputs"></div>
       <input type="submit" value="Submit">
   </form>

   <script>
       var addedWorkers = new Set();

       function addSelectedWorkers() {
           var select = document.getElementById('workers');
           var table = document.getElementById('selectedWorkersTable');
           var inputsDiv = document.getElementById('selectedWorkersInputs');
           
           for(var i = 0; i < select.selectedOptions.length; i++) {
               var option = select.selectedOptions[i];
               if (!addedWorkers.has(option.value)) {
                   addedWorkers.add(option.value);
                   
                   var row = table.insertRow();
                   row.insertCell(0).textContent = option.value;
                   row.insertCell(1).textContent = option.text;
                   
                   var input = document.createElement('input');
                   input.type = 'hidden';
                   input.name = 'workers';
                   input.value = option.value;
                   inputsDiv.appendChild(input);
               }
           }
       }
   </script>

   <%
   if ("POST".equalsIgnoreCase(request.getMethod())) {
       String dateStr = request.getParameter("date");
       String machineId = request.getParameter("machineId");
       String[] workerIds = request.getParameterValues("workers");

       if (dateStr != null && workerIds != null && workerIds.length > 0) {
           try {
               Date date = new SimpleDateFormat("yyyy-MM-dd").parse(dateStr);
               List<Integer> workersIds = new ArrayList<>();
               for (String id : workerIds) {
                   workersIds.add(Integer.parseInt(id));
               }

               boolean result = Maintenance.addMaintenance(date, 
                                                         Integer.parseInt(machineId), 
                                                         workersIds,site.getMaintenanceManagers().get(0).getIdUser());

               response.sendRedirect(result ? "JSPManager.jsp" : "Error.jsp");
           } catch (Exception e) {
               e.printStackTrace();
               response.sendRedirect("Error.jsp");
           }
       }
   }
   %>
</body>
</html>