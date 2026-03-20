package com.student;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/studentlogin")
public class studentlogin extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter writer = resp.getWriter();

        
        String name = req.getParameter("name");
        int regnum = Integer.parseInt(req.getParameter("regnum"));
        int tamil = Integer.parseInt(req.getParameter("tamilmark"));
        int english = Integer.parseInt(req.getParameter("englishmark"));
        int maths = Integer.parseInt(req.getParameter("mathsmark"));
        int social = Integer.parseInt(req.getParameter("SocialSci"));
        int science = Integer.parseInt(req.getParameter("Science"));

       
        int total = tamil + english + maths + social + science;
        int avg = total / 5;

        
        writer.println("<html>");
        writer.println("<head>");
        writer.println("<title>Result</title>");
        writer.println("<link rel='stylesheet' href='style.css'>");
        writer.println("</head>");
        writer.println("<body>");

        writer.println("<div class='result-box'>");
        writer.println("<h2>Student Result</h2>");

        writer.println("<p><b>Name:</b> " + name + "</p>");
        writer.println("<p><b>Reg No:</b> " + regnum + "</p>");

        writer.println("<p><b>Total:</b> " + total + "</p>");
        writer.println("<p><b>Average:</b> " + avg + "</p>");

      
        if (tamil < 35 || english < 35 || maths < 35 || social < 35 || science < 35) {

            writer.println("<p class='fail'>Result: FAIL </p>");
            writer.println("<p><b>Failed Subjects:</b></p>");

            if (tamil < 35) writer.println("<p>Tamil</p>");
            if (english < 35) writer.println("<p>English</p>");
            if (maths < 35) writer.println("<p>Maths</p>");
            if (social < 35) writer.println("<p>Social Science</p>");
            if (science < 35) writer.println("<p>Science</p>");

        } else {

            writer.println("<p class='pass'>Result: PASS </p>");

            
            if (avg >= 90) {
                writer.println("<p><b>Grade: A</b></p>");
            } else if (avg >= 80) {
                writer.println("<p><b>Grade: B</b></p>");
            } else if (avg >= 70) {
                writer.println("<p><b>Grade: C</b></p>");
            } else if (avg >= 50) {
                writer.println("<p><b>Grade: D</b></p>");
            } else {
                writer.println("<p><b>Grade: E</b></p>");
            }
        }

       
        writer.println("<br>");
        writer.println("<a href='index.html'>⬅ Go Back</a>");

        writer.println("</div>");
        writer.println("</body>");
        writer.println("</html>");
    }
}