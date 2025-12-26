package servlet;

import db.DBUtil;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students(name,email,year) VALUES (?,?,?)");
            ps.setString(1, request.getParameter("name"));
            ps.setString(2, request.getParameter("email"));
            ps.setInt(3, Integer.parseInt(request.getParameter("year")));
            ps.executeUpdate();
            response.sendRedirect("show_all");
        } catch (Exception e) {
            response.getWriter().print(e.getMessage());
        }
    }
}