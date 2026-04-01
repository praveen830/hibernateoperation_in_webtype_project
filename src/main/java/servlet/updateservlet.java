package servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import services.registerservices;
@WebServlet("/update")
public class updateservlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String name=req.getParameter("name");
		String newemail=req.getParameter("newemail");
		registerservices ser=new registerservices();
		ser.update(name, newemail);
		resp.sendRedirect("NewFile.jsp");
		}

}
