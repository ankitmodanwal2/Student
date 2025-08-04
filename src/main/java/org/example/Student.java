package org.example;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class Student extends HttpServlet {
 public void service(HttpServletRequest req, HttpServletResponse res)throws IOException{
     res.setContentType("text/html");
     PrintWriter out=res.getWriter();
     String sql="select * from students";
     String url="jdbc:mysql://localhost:3306/studentdb";
     String username="myuser";
     String password="Esoft@1234";
     try {
         Class.forName("com.mysql.cj.jdbc.Driver");
         Connection conn = DriverManager.getConnection(url, username, password);
         Statement stmt= conn.createStatement();
        ResultSet rs= stmt.executeQuery(sql);
        out.println("<html><body>");
        while(rs.next()){
            out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", Email: " + rs.getString("email") + "<br>");
        }
         out.println("</body></html>");
     }
     catch(Exception e){
         out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
     }

 }
}
