package servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernate.models.studentregister;
import services.registerservices;
@WebServlet("/getby")
public class getbyservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String email=req.getParameter("email");
		
		registerservices ser=new registerservices();
		 List<studentregister> l=ser.getby(email);
		 System.out.println("Email: " + email);
		 System.out.println("List size: " + l.size());
		req.setAttribute("data",l);
		
		req.getRequestDispatcher("show.jsp").forward(req, resp);
		
	}

}
