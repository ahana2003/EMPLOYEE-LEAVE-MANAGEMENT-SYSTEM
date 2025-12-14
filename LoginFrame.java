import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    public LoginFrame() {
        setTitle("Login");
        setSize(420, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = ThemeUtils.panel(400, 480);

        JLabel title = ThemeUtils.label("Employee Login", 26);
        title.setBounds(110, 40, 300, 40);
        panel.add(title);

        JLabel emailL = ThemeUtils.label("Email", 16);
        emailL.setBounds(50, 120, 200, 25);
        panel.add(emailL);

        JTextField emailF = ThemeUtils.textField();
        emailF.setBounds(50, 150, 300, 35);
        panel.add(emailF);

        JLabel passL = ThemeUtils.label("Password", 16);
        passL.setBounds(50, 210, 200, 25);
        panel.add(passL);

        JPasswordField passF = ThemeUtils.passField();
        passF.setBounds(50, 240, 300, 35);
        panel.add(passF);

        JButton loginB = ThemeUtils.neonButton("LOGIN");
        loginB.setBounds(120, 310, 160, 40);
        panel.add(loginB);

        JButton regB = ThemeUtils.neonButton("REGISTER");
        regB.setBounds(120, 370, 160, 40);
        panel.add(regB);

        // Login Logic
        loginB.addActionListener(e -> {
            String email = emailF.getText();
            String pass = new String(passF.getPassword());

            for (Employee emp : DataStore.employees) {
                if (emp.email.equals(email) && emp.password.equals(pass)) {
                    if (emp.email.equals("admin@sys.com")) {
                        new AdminFrame().setVisible(true);
                    } else {
                        new DashboardFrame(emp).setVisible(true);
                    }
                    dispose();
                    return;
                }
            }
            JOptionPane.showMessageDialog(this, "Invalid Login");
        });

        // Registration
        regB.addActionListener(e -> new RegisterFrame().setVisible(true));

        add(panel);
    }
}
