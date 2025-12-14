import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(Employee emp) {

        setTitle("Employee Dashboard - " + emp.name);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = ThemeUtils.panel(400, 380);

        JLabel title = ThemeUtils.label("Welcome, " + emp.name, 22);
        title.setBounds(80, 30, 300, 30);
        panel.add(title);

        JLabel leaveLabel = ThemeUtils.label("Leave Balance: " + emp.leaveBalance, 18);
        leaveLabel.setBounds(80, 80, 300, 30);
        panel.add(leaveLabel);

        JButton requestBtn = ThemeUtils.neonButton("Apply Leave");
        requestBtn.setBounds(120, 150, 160, 40);
        panel.add(requestBtn);

        JButton viewBtn = ThemeUtils.neonButton("View Requests");
        viewBtn.setBounds(120, 210, 160, 40);
        panel.add(viewBtn);

        JButton logoutBtn = ThemeUtils.neonButton("Logout");
        logoutBtn.setBounds(120, 270, 160, 40);
        panel.add(logoutBtn);

        // Action Listeners
        requestBtn.addActionListener(e -> new LeaveRequestFrame(emp, leaveLabel).setVisible(true));
        viewBtn.addActionListener(e -> new StatusFrame(emp).setVisible(true));
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        add(panel);
    }
}
