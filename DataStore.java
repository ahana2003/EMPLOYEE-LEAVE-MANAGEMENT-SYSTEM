import java.util.ArrayList;

public class DataStore {

    public static ArrayList<Employee> employees = new ArrayList<>();
    public static ArrayList<LeaveRequest> leaveRequests = new ArrayList<>();

    public static Employee admin = new Employee("Admin", "admin@sys.com", "123", 999);

    static {
        employees.add(admin); // default admin
    }
}
