import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/student")
public class StudentServlet extends HttpServlet {

    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name =
                request.getParameter("name");

        String course =
                request.getParameter("course");

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "root");

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into students(name,course) values(?,?)");

            ps.setString(1,name);
            ps.setString(2,course);

            ps.executeUpdate();

            con.close();

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        request.setAttribute(
                "name",
                name);

        request.setAttribute(
                "course",
                course);

        RequestDispatcher rd =
                request.getRequestDispatcher(
                        "success.jsp");

        rd.forward(
                request,
                response);
    }
}