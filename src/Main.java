public class Main {
    public static void main(String[] args) {
        // Create an Employee
        Employee emp1 = new Employee(1, "Alice Smith", "Engineering", "smithalice001@gmail.com");
        Employee emp2 = new Employee(2, "Bob Johnson", "Marketing", "bob123@gmail.com");
        Employee emp3 = new Employee(3, "Charlie Brown", "HR", "cbrown32@gmail.com");

        // Creating Requests
        LeaveRequest req1 = new LeaveRequest(101, emp1, "2024-07-01", "2024-07-10", "Vacation");
        LeaveRequest req2 = new LeaveRequest(102, emp2, "2024-08-15", "2024-08-20", "Medical Leave");
        LeaveRequest req3 = new LeaveRequest(103, emp3, "2024-09-05", "2024-09-12", "Family Event");

        // Displaying Employee and Leave Request Details
        System.out.println(emp1);
    }
}