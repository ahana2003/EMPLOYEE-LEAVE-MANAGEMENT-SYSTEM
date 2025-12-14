import javax.swing.*;

public class LeaveRequestFrame extends JFrame {

    public LeaveRequestFrame(Employee emp, JLabel leaveLabel) {

        setTitle("Apply Leave");
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = ThemeUtils.panel(400, 380);

        JLabel title = ThemeUtils.label("Apply Leave", 22);
        title.setBounds(120, 30, 200, 30);
        panel.add(title);

        JLabel daysL = ThemeUtils.label("Number of Days", 16);
        daysL.setBounds(50, 90, 200, 25);
        panel.add(daysL);

        JTextField daysF = ThemeUtils.textField();
        daysF.setBounds(50, 120, 300, 35);
        panel.add(daysF);

        JLabel reasonL = ThemeUtils.label("Reason", 16);
        reasonL.setBounds(50, 170, 200, 25);
        panel.add(reasonL);

        JTextField reasonF = ThemeUtils.textField();
        reasonF.setBounds(50, 200, 300, 35);
        panel.add(reasonF);

        JButton submitBtn = ThemeUtils.neonButton("Submit");
        submitBtn.setBounds(120, 270, 160, 40);
        panel.add(submitBtn);

        submitBtn.addActionListener(e -> {

            String daysText = daysF.getText();
            String reason = reasonF.getText();

            if (daysText.isEmpty() || reason.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            int days = Integer.parseInt(daysText);

            if (days > emp.leaveBalance) {
                JOptionPane.showMessageDialog(this, "Insufficient leave balance!");
                return;
            }

            LeaveRequest lr = new LeaveRequest(emp.id, emp.name, days, reason);
            DataStore.leaveRequests.add(lr);

            JOptionPane.showMessageDialog(this, "Leave Request Submitted!");
            dispose();
        });

        add(panel);
    }
}
