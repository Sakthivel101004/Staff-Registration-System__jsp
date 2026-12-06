package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Staffregistermodel;
import service.Staffregistrationservice;

@WebServlet("/staffregistration")
public class Staffregistrationcontroler extends HttpServlet {

	@Override
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		
		String id=req.getParameter("id");
		String name=req.getParameter("name");
		String role=req.getParameter("role");
		String password=req.getParameter("password");
		String email=req.getParameter("email");
		
		Staffregistermodel model=new Staffregistermodel(id, name, role, password, email);
		Staffregistrationservice ser=new Staffregistrationservice();
		String result=ser.insert(model);
		
		
	
		
		if(result.equals("Register succesfully ...!")) {
			try {
				Thread.sleep(2000);
				res.sendRedirect("Stafflogin.jsp");
			} catch (InterruptedException e) {
				
			}
			
		}
		else {
			res.setContentType("text/html");
			PrintWriter out=res.getWriter();
			out.println("<h1>"+result+"</h1>");
		}
	}
}

