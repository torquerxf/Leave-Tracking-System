import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // // Create an Employee
        // Employee emp1 = new Employee(1, "Alice Smith", "Engineering", "smithalice001@gmail.com");
        // Employee emp2 = new Employee(2, "Bob Johnson", "Marketing", "bob123@gmail.com");
        // Employee emp3 = new Employee(3, "Charlie Brown", "HR", "cbrown32@gmail.com");

        // // Creating Requests
        // LeaveRequest req1 = new LeaveRequest(101, emp1, "2024-07-01", "2024-07-10", "Vacation");
        // LeaveRequest req2 = new LeaveRequest(102, emp2, "2024-08-15", "2024-08-20", "Medical Leave");
        // LeaveRequest req3 = new LeaveRequest(103, emp3, "2024-09-05", "2024-09-12", "Family Event");

        // // Displaying Employee and Leave Request Details
        // System.out.println(emp1);
        Scanner scanner = new Scanner(System.in);
        int reqIdIdx = 100; // To auto-increment request IDs
        Employee[] employees = new Employee[5];
        int empIdx = 0; // To track number of employees
        LeaveRequest[] requests = new LeaveRequest[5];
        int reqIdx = 0; // To track number of requests

        while (true){
            System.out.println("Enter 1 to create Employee, 2 to create Leave Request, 3 to check the Leave status, any key to exit:");
            String userInput = scanner.nextLine();
            
            if (userInput.equals("1")) {
                try {
                    System.out.println("Enter Employee ID:");
                    int empId = Integer.parseInt(scanner.nextLine()); // can throw Number format Exception

                    System.out.println("Enter Employee Name:");
                    String empName = scanner.nextLine();

                    System.out.println("Enter Employee Department:");
                    String empDept = scanner.nextLine();

                    System.out.println("Enter Employee Email:");
                    String empEmail = scanner.nextLine();
                    EmailValidator.validateEmail(empEmail); // can throw InvalidEmailException
                    
                    Employee newEmp = new Employee(empId, empName, empDept, empEmail);
                    employees[empIdx++] = newEmp;
                    System.out.println("Employee created: " + newEmp);
                } catch (NumberFormatException nfe) {
                    System.out.println("Invalid input. Employee ID must be an integer.");
                    continue; // skip the rest of the loop and prompt again
                } catch (InvalidEmailException iee) {
                    System.err.println(iee.getMessage());
                    continue; // skip the rest of the loop and prompt again
                }
            } else if (userInput.equals("2")) {
                System.out.println("Enter Employee ID for the request:");
                int empId = Integer.parseInt(scanner.nextLine());
                // Find employee by ID
                Employee reqEmp = null;
                for (int i = 0; i < empIdx; i++) {
                    if (employees[i].getEmployeeId() == empId) {
                        reqEmp = employees[i];
                        break;
                    }
                }
                if (reqEmp == null) {
                    System.out.println("Employee not found. Please create the employee first.");
                    continue;
                }
                int reqId = reqIdIdx++;
                
                System.out.println("Enter Start Date (YYYY-MM-DD):");
                String startDate = scanner.nextLine();
                System.out.println("Enter End Date (YYYY-MM-DD):");
                String endDate = scanner.nextLine();
                System.out.println("Enter Reason for Leave:");
                String reason = scanner.nextLine();
                
                LeaveRequest newReq = new LeaveRequest(reqId, reqEmp, startDate, endDate, reason);
                requests[reqIdx++] = newReq;
                System.out.println("Leave Request created: " + newReq);
            } else if (userInput.equals("3")) {
                System.out.println("Enter Leave Request ID to check status:");
                int reqId = Integer.parseInt(scanner.nextLine());
                // Find request by ID
                LeaveRequest req = null;
                for (int i = 0; i < reqIdx; i++) {
                    if (requests[i].getRequestInd() == reqId) {
                        req = requests[i];
                        break;
                    }
                }
                if (req == null) {
                    System.out.println("Leave Request not found.");
                    continue;
                }
                System.out.println("Leave Request Status: " + req.getStatus());
            } else {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}