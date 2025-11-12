package bento;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // テスト用 100人分社員IDとパスワード

	
    private static final Map<String, String> USER_DB = new HashMap<>();
    static {
        for (int i = 1; i <= 100; i++) {
            String id = String.format("%04d", i);   // 0001～0100
            String pass = "pass" + i;               // pass1～pass100
            USER_DB.put(id, pass);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        String employeeId = request.getParameter("employeeId");
        String password = request.getParameter("password");

        if(employeeId != null && password != null 
           && USER_DB.containsKey(employeeId) 
           && USER_DB.get(employeeId).equals(password)) {

            HttpSession session = request.getSession();
            session.setAttribute("employeeId", employeeId);

            response.sendRedirect("order.jsp");
        } else {
            request.setAttribute("error", "社員IDまたはパスワードが正しくありません");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
