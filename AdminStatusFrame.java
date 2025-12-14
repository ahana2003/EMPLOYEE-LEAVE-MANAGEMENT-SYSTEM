import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminStatusFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public AdminStatusFrame() {
        setTitle("All Leave Requests");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(new String[]{"ID", "Employee", "Days", "Reason", "Status"}, 0);
        table = new JTable(model);
        loadData();

        JButton approveBtn = ThemeUtils.neonButton("Approve");
        JButton rejectBtn = ThemeUtils.neonButton("Reject");

        approveBtn.setBounds(150, 320, 120, 40);
        rejectBtn.setBounds(400, 320, 120, 40);

        approveBtn.addActionListener(e -> updateStatus("Approved"));
        rejectBtn.addActionListener(e -> updateStatus("Rejected"));

        setLayout(null);
        add(new JScrollPane(table)).setBounds(20, 20, 650, 280);
        add(approveBtn);
        add(rejectBtn);
    }

    private void loadData() {
        model.setRowCount(0);
        for (LeaveRequest lr : DataStore.leaveRequests) {
            model.addRow(new Object[]{
                    lr.id,
                    lr.employeeName,
                    lr.days,
                    lr.reason,
                    lr.status
            });
        }
    }

    private void updateStatus(String newStatus) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a request first!");
            return;
        }

        int id = (int) model.getValueAt(row, 0);

        for (LeaveRequest lr : DataStore.leaveRequests) {
            if (lr.id == id) {
                if (newStatus.equals("Approved") && lr.status.equals("Pending")) {
                    // Deduct leave balance
                    for (Employee emp : DataStore.employees) {
                        if (emp.id == lr.empId) {
                            if (emp.leaveBalance >= lr.days) {
                                emp.leaveBalance -= lr.days;
                            } else {
                                JOptionPane.showMessageDialog(this, "Employee has insufficient leave balance!");
                                return;
                            }
                        }
                    }
                }
                lr.status = newStatus;
                break;
            }
        }

        loadData();
        JOptionPane.showMessageDialog(this, "Request " + newStatus + "!");
    }
}
