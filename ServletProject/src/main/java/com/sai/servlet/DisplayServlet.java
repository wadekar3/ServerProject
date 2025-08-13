package com.sai.servlet;

	import java.io.*;
	import jakarta.servlet.*;
	import jakarta.servlet.annotation.*;
	@WebServlet("/dis")
	public class DisplayServlet implements Servlet 
	{
		@Override
		public void init(ServletConfig scf) throws ServletException
		{
			//NoCode
		}
		@Override
		public void service(ServletRequest req,ServletResponse res) throws ServletException, 
				   IOException
		{
			String uName = req.getParameter("uname");
			String mId = req.getParameter("mid");
			PrintWriter pw = res.getWriter();
			
			
			
			res.setContentType("text/html");
	        pw.println("<html>");
	        pw.println("<head>");
	        pw.println("<link rel='stylesheet' type='text/css' href='Style.css'>"); // Add path to your CSS file
	        pw.println("</head>");
	        pw.println("<body>");
	        
	        pw.println("<div class='container'>");
	        pw.println("<h2>******Details*******</h2>");
	        pw.println("<p>UserName: " + uName + "</p>");
	        pw.println("<p>MailId: " + mId + "</p>");
	        pw.println("</div>");
	        
	        pw.println("</body>");
	        pw.println("</html>");
		}
		@Override
		public void destroy()
		{
			//NoCode
		}
		@Override
		public String getServletInfo()
		{
			return "Display Servlet";
		}
		@Override
		public ServletConfig getServletConfig()
		{
			return this.getServletConfig();
		}
	}

