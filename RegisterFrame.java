import javax.swing.*;

public class RegisterFrame extends JFrame {

    public RegisterFrame() {

        setTitle("Register Employee");
        setSize(420, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = ThemeUtils.panel(400, 480);

        JLabel title = ThemeUtils.label("Register Employee", 26);
        title.setBounds(80, 30, 300, 40);
        panel.add(title);

        JLabel nameL = ThemeUtils.label("Name", 16);
        nameL.setBounds(50, 110, 200, 25);
        panel.add(nameL);

        JTextField nameF = ThemeUtils.textField();
        nameF.setBounds(50, 140, 300, 35);
        panel.add(nameF);

        JLabel emailL = ThemeUtils.label("Email", 16);
        emailL.setBounds(50, 190, 200, 25);
        panel.add(emailL);

        JTextField emailF = ThemeUtils.textField();
        emailF.setBounds(50, 220, 300, 35);
        panel.add(emailF);

        JLabel passL = ThemeUtils.label("Password", 16);
        passL.setBounds(50, 270, 200, 25);
        panel.add(passL);

        JPasswordField passF = ThemeUtils.passField();
        passF.setBounds(50, 300, 300, 35);
        panel.add(passF);

        JButton regB = ThemeUtils.neonButton("CREATE");
        regB.setBounds(120, 360, 160, 40);
        panel.add(regB);

        regB.addActionListener(e -> {
            String name = nameF.getText();
            String email = emailF.getText();
            String pass = new String(passF.getPassword());

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            DataStore.employees.add(new Employee(name, email, pass, 20));

            JOptionPane.showMessageDialog(this, "Employee Registered!");
            dispose();
        });

        add(panel);
    }
}
