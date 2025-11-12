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

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    // 社員IDごとの注文状況を保存（簡易、サーバー再起動でリセット）
    private static final Map<String, String> ORDERS = new HashMap<>();

    static {
        // 100人分のテストデータを初期化（全員「未注文」）
        for (int i = 1; i <= 100; i++) {
            String id = String.format("%04d", i); // 0001～0100
            ORDERS.put(id, "未注文");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String employeeId = (String) session.getAttribute("employeeId");

        if (employeeId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String order = request.getParameter("order"); // "yes" または "no"
        ORDERS.put(employeeId, order.equals("yes") ? "注文する" : "注文しない");

        response.sendRedirect("summary.jsp");
    }

    // 集計用メソッド
    public static Map<String, String> getOrders() {
        return ORDERS;
    }
}
