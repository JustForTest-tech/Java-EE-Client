package servlet;

import java.io.IOException;

import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import pojo.Maintenance;

/**
 * Servlet implementation class AttributionsServlet
 */
@WebServlet("/AttributionsServlet")
public class AttributionsServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AttributionsServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("Dans la servlet attribution");

        
        HttpSession session = request.getSession(false);
        if (session == null) {
            
            response.sendRedirect(request.getContextPath() + "/bigbang");
            return; 
        }

        
        int workerId = (int) session.getAttribute("id");
       
        System.out.println("ID de l'ouvrier récupéré depuis la session : " + workerId);

        try {
           
            List<Maintenance> maintenances = Maintenance.getMaintenancesForWorker(workerId);

            if (maintenances != null && !maintenances.isEmpty()) {
              
                request.setAttribute("maintenances", maintenances);
            } else {
                
                request.setAttribute("message", "Aucune maintenance trouvée pour cet ouvrier.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("message", "Erreur lors de la récupération des maintenances.");
        }

     
        RequestDispatcher dispatcher = request.getRequestDispatcher("/View/JSPAttributions.jsp");
        dispatcher.forward(request, response);
    }


	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
