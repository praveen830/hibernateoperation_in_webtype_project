package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernate.models.studentregister;
import services.registerservices;
@WebServlet("/register")
public class registerservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=req.getParameter("name");
		String username=req.getParameter("username");
		long pinnumber=Long.parseLong(req.getParameter("pinnumber"));
		String eamil=req.getParameter("email");
		String password=req.getParameter("password");
		long mobilenumber=Long.parseLong(req.getParameter("mobilenumber"));
		studentregister sd=new studentregister();
				
		sd.setName(name);
		sd.setUsername(username);
		sd.setPinnumber(pinnumber);
		sd.setEmail(eamil);
		sd.setPassword(password);
		sd.setMobilenumber(mobilenumber);
		registerservices rs=new registerservices();
		rs.insertion(sd);
		resp.sendRedirect("NewFile.jsp");
		
		
	}

}
