package servlet;

import pojo.Machine;
import pojo.Site;
import pojo.Zone;
import enums.MaintenanceStatus;
import enums.MachineType;
import enums.OperatingStatus;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DAO.MachineDAO;
import DAO.ZoneDAO;

import java.io.IOException;
import java.util.List;

@WebServlet("/machine")
public class MachineServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String action = request.getParameter("action");
        ServletContext context = getServletContext();
        
        HttpSession session = request.getSession(false);

        if (session == null) {
            System.out.println("Session null");
            response.sendRedirect(request.getContextPath() + "/bigbang");
            return;
        }
        
        try {
            List<Machine> machines = Machine.getAllMachines();
            List<Zone> zones = Zone.getAllZones();
            if (action == null) {
                for (Machine machine : machines) {
                	System.out.println("Machine ID: " + machine.getId_machine());
                	System.out.println("Status: " + machine.getStatus());
                	System.out.println("Type: " + machine.getTypeMachine());
                	System.out.println("----------------------------");
                	}
                request.setAttribute("machines", machines);
                request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);
            } else {
                switch (action) {
                    case "add":
                        System.out.println(" JUSTE AVANT LA RECUPERATION DES ZONES");
                    	for (Zone zone : zones) {
                    	    System.out.println("Zone ID: " + zone.getIdZone());
                    	    System.out.println("Zone Lettre: " + zone.getLetter());
                    	    System.out.println("Zone Code: " + zone.getCode());
                    	    if (zone.getSite() != null) {
                    	        System.out.println("Site ID: " + zone.getSite().getIdSite());
                    	        System.out.println("Site City: " + zone.getSite().getCity());
                    	    } else {
                    	        System.out.println("Site est NULL pour cette zone.");
                    	    }
                    	    System.out.println("----------------------------");
                    	}
                        System.out.println(OperatingStatus.values());
                        System.out.println(MachineType.values());
                        System.out.println(zones.toString());
                        
                        request.setAttribute("maintenanceStatuses", OperatingStatus.values());
                        System.out.println(OperatingStatus.values());
                        request.setAttribute("machineTypes", MachineType.values());
                        request.setAttribute("zones", zones);
                        System.out.println("Zones envoyées au JSP : " + zones.size());
                        request.getRequestDispatcher("View/JSPaddMachine.jsp").forward(request, response);
                        break;
                    case "delete":
                    	System.out.println("case deltete");
                    	 List<Machine> machinesToDelete = Machine.getAllMachines();
                    	 
                    	 for (Machine machine : machinesToDelete) {
                         	System.out.println("machinesToDelete ID: " + machine.getId_machine());
                         	System.out.println("Status de machinesToDelete: " + machine.getStatus());
                         	System.out.println("Type de machinesToDelete: " + machine.getTypeMachine());
                         	System.out.println("----------------------------");
                         	}
                    	    request.setAttribute("machines", machinesToDelete);
                    	    request.getRequestDispatcher("View/JSPdeleteMachine.jsp").forward(request, response);
                        break;
                    case "edit":
                    	System.out.println("-------Dans Edit--------");
                     	for (Zone zone : zones) {
                     	    System.out.println("Zone ID: " + zone.getIdZone());
                     	    System.out.println("Zone Lettre: " + zone.getLetter());
                     	    System.out.println("Zone Code: " + zone.getCode());
                     	    if (zone.getSite() != null) {
                     	        System.out.println("Site ID: " + zone.getSite().getIdSite());
                     	        System.out.println("Site City: " + zone.getSite().getCity());
                     	    } else {
                     	        System.out.println("Site est NULL pour cette zone.");
                     	    }
                     	    System.out.println("----------------------------");
                     	}
                     	
                     	for (Machine machine : machines) {
                        	System.out.println("Machine ID: " + machine.getId_machine());
                        	System.out.println("Status: " + machine.getStatus());
                        	System.out.println("Type: " + machine.getTypeMachine());
                        	System.out.println("----------------------------");
                        	}
                      
                         request.setAttribute("zones", zones);
                         request.setAttribute("machines", machines);  
                         request.getRequestDispatcher("View/JSPModifyMachine.jsp").forward(request, response);
                        break;
                    case "Associer":
                    	System.out.println("-------Dans Associer--------");
                     	for (Zone zone : zones) {
                     	    System.out.println("Zone ID: " + zone.getIdZone());
                     	    System.out.println("Zone Lettre: " + zone.getLetter());
                     	    System.out.println("Zone Code: " + zone.getCode());
                     	    if (zone.getSite() != null) {
                     	        System.out.println("Site ID: " + zone.getSite().getIdSite());
                     	        System.out.println("Site City: " + zone.getSite().getCity());
                     	    } else {
                     	        System.out.println("Site est NULL pour cette zone.");
                     	    }
                     	    System.out.println("----------------------------");
                     	}
                         System.out.println(OperatingStatus.values());
                         System.out.println(MachineType.values());
                         System.out.println(zones.toString());
                      
                         request.setAttribute("zones", zones);
                         request.setAttribute("machines", machines);
                         request.setAttribute("OperatingStatus", OperatingStatus.values()); // Ajout des valeurs de OperatingStatus
                         request.setAttribute("MachineType", MachineType.values());    
                         request.getRequestDispatcher("View/JSPAssociateMZ.jsp").forward(request, response);
                        break;
                    case "Identify":
                        System.out.println("-------Dans Associer--------"); 
                        List<Machine> machineZone = Machine.MachineZone();
                        
                        for (Machine machine : machineZone) {
                        	
                            System.out.println("Dans Associer Machine ID: " + machine.getId_machine());
                            System.out.println("Dans Associer Zones associées : ");
                            for (Zone zone : machine.getZones()) {
                                System.out.println("Dans Associer - Zone ID: " + zone.getIdZone() + ", Letter: " + zone.getLetter());
                            }
                        }
                        
                        request.setAttribute("machineZone", machineZone);
                        request.getRequestDispatcher("View/JSPIdentify.jsp").forward(request, response);
                        break;
                    default:
                        response.sendRedirect("View/Authentification.jsp");
                        break;
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération des machines : " + e.getMessage());
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        ServletContext context = getServletContext(); 
        try {
            if ("add".equals(request.getParameter("action"))) {
            	String statusStr = request.getParameter("status");
                String typeStr = request.getParameter("type");
                int zoneId = Integer.parseInt(request.getParameter("zone"));

                
                System.out.println("Status sélectionné: " + statusStr);
                System.out.println("Type de machine sélectionné: " + typeStr);
                System.out.println("Zone sélectionnée ID: " + zoneId);
                
               System.out.println(" JUSTE AVANT LA RECUPERATION DES ZONES");
                List<Zone> zones = Zone.getAllZones();
                
                
                Zone selectedZone = null;
                for (Zone zone : zones) {
                    if (zone.getIdZone() == zoneId) {
                        selectedZone = zone;
                        break; 
                    }
                }
                
                if (selectedZone != null) {
                    
                    Site site = selectedZone.getSite();  
                    
                    
                    System.out.println("Site selectioné: " + site.getCity() + " (ID: " + site.getIdSite() + ")");
                    System.out.println("zone selectioné: " + selectedZone.getLetter() + " (ID: " + selectedZone.getIdZone() + ")");
                    OperatingStatus status = OperatingStatus.valueOf(statusStr);
                    MachineType type = MachineType.valueOf(typeStr);
                    System.out.println("aefklznesssssss");
                    Machine machine = Machine.addMachine(status, type, site, selectedZone);

                    
                    request.setAttribute("successMessage", "Machine créée !");

                    
                    request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);
                } else {
                    request.setAttribute("erreur", "Zone non trouvée.");
                    request.getRequestDispatcher("View/Authentification.jsp").forward(request, response);
                }

                
            }
            else if ("delete".equals(request.getParameter("action"))) {
                
                int machineId = Integer.parseInt(request.getParameter("idMachine"));
                System.out.println("zzzzzzz");
                boolean deleted = Machine.deleteMachine(machineId);
                System.out.println("eeeeeeeee");
                if (deleted) {
                    request.setAttribute("successMessage", "Machine delete !");
                    request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);
                    return; 
                } else {
                    request.setAttribute("erreur", "Erreur lors de la suppression de la machine.");
                }
                request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);
            }
            else if ("edit".equals(request.getParameter("action"))) {
            	 int machineId = Integer.parseInt(request.getParameter("machineId"));
            	    String status = request.getParameter("status");
            	    String type = request.getParameter("type");
            	    int zoneId = Integer.parseInt(request.getParameter("zone"));
            	       System.out.println("Machine ID: " + machineId);
            	       System.out.println("Status: " + status);
            	       System.out.println("Type: " + type);
            	       System.out.println("Zone ID: " + zoneId);
            	       
            	       boolean val = Machine.ModifyMachine(machineId, status, type, zoneId);
            	       if (val) {
            	    	   System.out.println("val : " + val);
                           request.setAttribute("successMessage", "Machine modifier !");
                           request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);
                           return; 
                       } else {
                           request.setAttribute("erreur", "Erreur lors de la suppression de la machine.");
                       }
            	       request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);   
            }
            else if ("Associer".equals(request.getParameter("action"))) {
                
                int machineId = Integer.parseInt(request.getParameter("machineId"));
                int zoneId = Integer.parseInt(request.getParameter("zoneId"));

                
                System.out.println("MMachine ID sélectionné : " + machineId);
                System.out.println("ZZone ID sélectionné : " + zoneId);
                boolean val = Machine.Associer(machineId, zoneId);
     	       if (val) {
     	    	   System.out.println("val : " + val);
                    request.setAttribute("successMessage", "Machine et zone Associer !");
                    request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);
                    return; 
                } else {
                    request.setAttribute("erreur", "Erreur lors de la suppression de la machine.");
                }
     	       request.getRequestDispatcher("View/JSPmachine.jsp").forward(request, response);   

            }


        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur lors de l'ajout de la machine : " + e.getMessage());
            request.getRequestDispatcher("View/error.jsp").forward(request, response);
        }
    }
}