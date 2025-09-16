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

import DAO.MaintenanceDAO;
import pojo.Machine;
import pojo.Maintenance;

/**
 * Servlet implementation class Maintenances
 */
@WebServlet("/Maintenances")
public class Maintenances extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Maintenances() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	HttpSession session = request.getSession(false);

        if (session == null) {
            System.out.println("Session null");
            response.sendRedirect(request.getContextPath() + "/bigbang");
            return;
        }
    	try {
			
    		List<Machine> machines = Machine.getMachinesMaintenances();
			for (Machine machine : machines) {
            	System.out.println("Machine ID: " + machine.getId_machine());
            	System.out.println("Status: " + machine.getStatus());
            	System.out.println("Type: " + machine.getTypeMachine());
            	System.out.println("----------------------------");
            	}
			request.setAttribute("machines", machines);
			RequestDispatcher dispatcher = request.getRequestDispatcher("View/maintenances.jsp");
			dispatcher.forward(request, response);
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
    }

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
