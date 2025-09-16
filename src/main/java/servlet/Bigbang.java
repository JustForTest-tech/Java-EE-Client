package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import pojo.Site;
import pojo.Users;

/**
 * Servlet implementation class bigbang
 */
@WebServlet("/bigbang")
public class Bigbang extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Bigbang() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        
      
        
        
        String matriculeStr = request.getParameter("matricule");
        if (matriculeStr == null || !matriculeStr.matches("^[0-9]{4,10}$")) {
            response.sendRedirect(request.getContextPath() + "/bigbang");
            return;
        }
        int matricule = Integer.parseInt(matriculeStr);
        String password = request.getParameter("password");
        if (password == null || !password.matches("^[a-zA-Z0-9]{4,15}$")) {
            response.sendRedirect(request.getContextPath() + "/bigbang");
            return;
        }

        try {
            
            int userType = Users.validateUser(matriculeStr, password); // Retourne 1, 2, ou 3
            System.out.println("userType: " + userType);

            if (userType == 2) {
                System.out.println("userType: " + userType);
                Site site = Site.getSiteCity(matricule);
                
                

                
                HttpSession session = request.getSession(true);
                
                int id=Users.getUserByMatricule(userType, matriculeStr);
                
                
                session.setAttribute("id", id);
                session.setAttribute("matricule", matricule);
                session.setAttribute("isConnected", true);
                session.setAttribute("site", site);
                session.setAttribute("user", userType);
                
               
                session.setMaxInactiveInterval(30 * 60);
                
                
               response.sendRedirect("View/JSPManager.jsp");

            } else if (userType == 1) {
            	 System.out.println("userType: " + userType);
                 Site site = Site.getSiteCity(matricule);
                 
                 
                 
                 
                 HttpSession session = request.getSession(true);
                 int id=Users.getUserByMatricule(userType, matriculeStr);
              
                 
                 session.setAttribute("id", id);
                 session.setAttribute("matricule", matricule);
                 session.setAttribute("isConnected", true);
                 session.setAttribute("site", site);
                 session.setAttribute("user", userType);
                 
                 
                 session.setMaxInactiveInterval(30 * 60);
                 
                 
                 //response.sendRedirect("View/JSPAccueilWorker.jsp");
                 response.sendRedirect(request.getContextPath() + "/machine");
            } else if (userType == 3) {
            	 System.out.println("userType: " + userType);
                 
                 
                 HttpSession session = request.getSession(true);
                 
                 int id=Users.getUserByMatricule(userType, matriculeStr);
              
                 
                 session.setAttribute("id", id);
                 session.setAttribute("matricule", matricule);
                 session.setAttribute("isConnected", true);
                 session.setAttribute("user", userType);
                 
                 
                 session.setMaxInactiveInterval(30 * 60);
                 
                 
                 response.sendRedirect("View/JSPSA.jsp");

            } else {
                
                request.setAttribute("errorMessage", "Utilisateur non reconnu");
                request.getRequestDispatcher("View/Authentification.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
           
            request.setAttribute("errorMessage", "Une erreur est survenue, veuillez réessayer.");
            request.getRequestDispatcher("View/Authentification.jsp").forward(request, response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.sendRedirect("View/Authentification.jsp");
    }

}