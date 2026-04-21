@WebServlet("/TransferServlet")
public class TransferServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String fromAcc = request.getParameter("fromAccount");
        String toAcc = request.getParameter("toAccount");
        double amount = Double.parseDouble(request.getParameter("amount"));

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/online_banking", "root", "password")) {
            con.setAutoCommit(false); // Enable Transaction Management
            
            // Deduct from Sender
            PreparedStatement ps1 = con.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE account_no = ?");
            ps1.setDouble(1, amount);
            ps1.setString(2, fromAcc);
            ps1.executeUpdate();

            // Add to Receiver
            PreparedStatement ps2 = con.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE account_no = ?");
            ps2.setDouble(1, amount);
            ps2.setString(2, toAcc);
            ps2.executeUpdate();

            con.commit(); // Save changes
            response.sendRedirect("dashboard.jsp?msg=Success");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?msg=Error");
        }
    }
}
