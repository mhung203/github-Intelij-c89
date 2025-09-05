package mhung.week1;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
public class SurveyServlet extends HttpServlet  {
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        // lay du lieu tu form
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String dob = request.getParameter("dob");
        String hear = request.getParameter("hear");
        String announce1 = request.getParameter("announce1");
        String announce2 = request.getParameter("announce2");
        String contact = request.getParameter("contact");
        // gan vao bean
        Survey survey = new Survey();
        survey.setFirstName(firstName);
        survey.setLastName(lastName);
        survey.setEmail(email);
        survey.setDob(dob);
        survey.setHear(hear);
        survey.setAnnounce1(announce1);
        survey.setAnnounce2(announce2);
        survey.setContact(contact);
        // Gửi lên request scope
        request.setAttribute("survey", survey);
        // Forward sang thanks.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("thank.jsp");
        dispatcher.forward(request, response);

    }
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }
}
