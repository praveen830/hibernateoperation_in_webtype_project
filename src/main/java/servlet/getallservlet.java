package servlet;

import java.io.IOException;
import java.net.Authenticator.RequestorType;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import hibernate.models.studentregister;
import services.registerservices;
@WebServlet("/getall")
public class getallservlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		registerservices service=new registerservices();
		List<studentregister> l=service.getall();
		req.setAttribute("data", l);
		req.getRequestDispatcher("show.jsp").forward(req, resp);
	}

}
