package Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.IllegalArgumentException;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	
	//private RegisterDao rtDao;
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userId = request.getParameter("userId");
		String password = request.getParameter("password");
		String name = request.getParameter("name");
		String address = request.getParameter("address");
		String country = request.getParameter("country");
		String postal_code = request.getParameter("postal_code");
		String email = request.getParameter("email");
		String sex = request.getParameter("sex");
		String language = request.getParameter("language");
		String about = request.getParameter("about");
		try {
			RegisterForm rf = new RegisterForm();
			rf.setUser_id(userId);
			rf.setPassword(password);
			rf.setName(name);
			rf.setAddress(address);
			rf.setCountry(country);
			rf.setPostal_code(postal_code);
			rf.setEmail(email);
			rf.setSex(sex);
			rf.setLanguage(language);
			rf.setAbout(about);
			System.out.println(rf.toString());
			response.sendRedirect("index.jsp");
		}catch(IllegalArgumentException e) {
			System.out.println("Error: " + e);
			response.sendRedirect("Registration.jsp");
		}		
	}
}