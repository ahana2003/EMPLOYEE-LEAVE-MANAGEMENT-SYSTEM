import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StatusFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public StatusFrame(Employee emp) {
        setTitle("Your Leave Requests");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        model = new DefaultTableModel(new String[]{"ID", "Days", "Reason", "Status"}, 0);
        table = new JTable(model);

        loadData(emp);

        add(new JScrollPane(table));
    }

    private void loadData(Employee emp) {
        model.setRowCount(0);

        for (LeaveRequest lr : DataStore.leaveRequests) {
            if (lr.empId == emp.id) {
                model.addRow(new Object[]{
                        lr.id,
                        lr.days,
                        lr.reason,
                        lr.status
                });
            }
        }
    }
}
