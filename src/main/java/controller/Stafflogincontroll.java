package controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Staffregistermodel;
import service.Staffloginservice;

@WebServlet("/stafflogin")
public class Stafflogincontroll extends HttpServlet{
	
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException {
		String id=req.getParameter("id");
		String password=req.getParameter("password");
		Staffregistermodel model=new Staffregistermodel();
		
		model.setId(id);
		model.setPassword(password);
		
		Staffloginservice service=new Staffloginservice();
		String result=service.select(model);
		
		res.setContentType("text/html");
		PrintWriter out=res.getWriter();
		out.println("<h1 style='color:green'>"+result+"</h1>");
	}

}
