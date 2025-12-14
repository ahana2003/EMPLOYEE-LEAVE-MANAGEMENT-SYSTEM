import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    public AdminFrame() {
        setTitle("Admin Panel");
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = ThemeUtils.panel(400, 380);

        JLabel title = ThemeUtils.label("Admin Dashboard", 24);
        title.setBounds(100, 30, 300, 30);
        panel.add(title);

        JButton viewRequestsBtn = ThemeUtils.neonButton("View All Leave Requests");
        viewRequestsBtn.setBounds(80, 100, 240, 40);
        panel.add(viewRequestsBtn);

        JButton viewEmpBtn = ThemeUtils.neonButton("View Employees");
        viewEmpBtn.setBounds(80, 160, 240, 40);
        panel.add(viewEmpBtn);

        JButton logoutBtn = ThemeUtils.neonButton("Logout");
        logoutBtn.setBounds(80, 220, 240, 40);
        panel.add(logoutBtn);

        // Action Listeners
        viewRequestsBtn.addActionListener(e -> new AdminStatusFrame().setVisible(true));

        viewEmpBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            for (Employee emp : DataStore.employees) {
                sb.append(emp.name).append(" | Email: ").append(emp.email)
                        .append(" | Leave: ").append(emp.leaveBalance).append("\n");
            }
            JOptionPane.showMessageDialog(this, sb.length() > 0 ? sb.toString() : "No Employees");
        });

        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        add(panel);
    }
}
