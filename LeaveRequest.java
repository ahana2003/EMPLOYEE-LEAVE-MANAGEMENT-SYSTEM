public class LeaveRequest {
    public static int counter = 1;

    public int id;
    public int empId;
    public String employeeName;
    public int days;
    public String reason;
    public String status = "Pending";

    public LeaveRequest(int empId, String employeeName, int days, String reason) {
        this.id = counter++;
        this.empId = empId;
        this.employeeName = employeeName;
        this.days = days;
        this.reason = reason;
    }
}
