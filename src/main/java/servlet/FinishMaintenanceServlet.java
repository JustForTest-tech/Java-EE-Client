package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import pojo.Maintenance;

/**
 * Servlet implementation class FinishMaintenanceServlet
 */
@WebServlet("/FinishMaintenanceServlet")
public class FinishMaintenanceServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public FinishMaintenanceServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	HttpSession session = request.getSession(false);

        
       
        String maintenanceId = request.getParameter("maintenanceId");
        if (session == null || maintenanceId==null) {
            System.out.println("Session null");
            response.sendRedirect(request.getContextPath() + "/bigbang");
            return;
        }

        if (maintenanceId != null) {
            
        	Maintenance maintenance = new Maintenance();
        	maintenance.setIdMaintenance(Integer.parseInt(maintenanceId));
            request.setAttribute("maintenance", maintenance);
            
            
            request.getRequestDispatcher("/View/JSPUpdateMaintenance.jsp").forward(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Maintenance ID is required.");
        }
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String maintenanceIdStr = request.getParameter("maintenanceId");
        String rapport = request.getParameter("rapport");
        String durationStr = request.getParameter("duration");
        
        
        if (rapport == null || !rapport.matches("^[a-zA-Z0-9 .:;()éèàç]{1,250}$")) {
            response.sendRedirect(request.getContextPath() + "/machine");
            return;
        }
        
        
        
        

        
        if (maintenanceIdStr != null && rapport != null && !rapport.isEmpty() && durationStr != null) {
            try {
                int maintenanceId = Integer.parseInt(maintenanceIdStr);
                int duration = Integer.parseInt(durationStr);
                if (duration <=0 || duration >24) {
                    response.sendRedirect(request.getContextPath() + "/machine");
                    return;
                }

                
                Maintenance maintenance = new Maintenance();
                maintenance.setIdMaintenance(maintenanceId);
                maintenance.setRapport(rapport);
                maintenance.setDuration(duration);
                
                System.out.println("rapport: "+ rapport + " duree : "+ duration + " id :"+maintenanceId);

                
                boolean updateSuccess;
				try {
					updateSuccess = maintenance.updateMaintenance(rapport, duration);
					System.out.println(updateSuccess);
					if (updateSuccess) {
						request.setAttribute("successMessage", "La maintenance a été mise à jour avec succès.");
	                   
						response.sendRedirect(request.getContextPath() + "/machine");
	                } else {
	                 
	                    request.setAttribute("errorMessage", "Erreur de mise à jour de la maintenance.");
	                    request.getRequestDispatcher("View/JSPUpdateMaintenance.jsp").forward(request, response);
	                }
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

           
                
            } catch (NumberFormatException e) {
        
                request.setAttribute("errorMessage", "Les données saisies sont incorrectes.");
                request.getRequestDispatcher("View/JSPUpdateMaintenance.jsp").forward(request, response);
            }
        } else {
            
            request.setAttribute("errorMessage", "Tous les champs sont requis.");
            request.getRequestDispatcher("View/JSPUpdateMaintenance.jsp").forward(request, response);
        }
    }

}
