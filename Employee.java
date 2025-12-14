public class Employee {
    public static int counter = 1;

    public int id;
    public String name;
    public String email;
    public String password;
    public int leaveBalance;

    public Employee(String name, String email, String password, int balance) {
        this.id = counter++;
        this.name = name;
        this.email = email;
        this.password = password;
        this.leaveBalance = balance;
    }
}

