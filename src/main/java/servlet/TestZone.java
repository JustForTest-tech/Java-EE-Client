package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.MachineDAO;
import DAO.ZoneDAO;
import pojo.Machine;
import pojo.Site;
import pojo.Zone;

/**
 * Servlet implementation class TestZone
 */
@WebServlet("/TestZone")
public class TestZone extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TestZone() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println(" JUSTE AVANT LA RECUPERATION DES ZONES");
        ZoneDAO  Z = new ZoneDAO();
     	List<Zone> zones = Z.getAllZones();
         for (Zone zone : zones) {
             System.out.println("Zone ID: " + zone.getIdZone());

             Site site = zone.getSite();
             if (site != null) {
                 System.out.println("Site ID: " + site.getIdSite());  // ID du site
             } else {
                 System.out.println("Aucun site associé à cette zone.");
             }
             System.out.println("----------------------------"); // Séparateur entre les zones
         }
         System.out.println("----------------------------------------------------------------------"); 
         
         MachineDAO machineDAO = new MachineDAO();
         List<Machine> machines = machineDAO.getAllMachinesWithDetails();
         for (Machine machine : machines) {
         	System.out.println("Machine ID: " + machine.getId_machine());
         	System.out.println("Status: " + machine.getStatus());
         	System.out.println("Type: " + machine.getTypeMachine());
         	System.out.println("----------------------------");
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
