public class LeaveRequest {
    // Properties
    private int requestId;
    private Employee employee;
    private String startDate;
    private String endDate;
    private String status; // e.g., "Pending", "Approved", "Denied"
    private String reason;

    // Constructor
    public LeaveRequest(int requestId, Employee employee, String startDate, String endDate, String reason){
        this.requestId = requestId;
        this.employee = employee;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "Pending"; // Default status
        this.reason = reason;
    }
    // Getters and Setters
    public int getRequestInd() {
        return requestId;
    }
    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public Employee getEmployee() {
        return employee;
    }
    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getStartDate() {
        return startDate;
    }
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }
    public void setReason(String reason) {
        this.reason = reason;
    }

    // Method to calculate the remaining leave balance after a request
    public void calculateRemainingLeaveBalance(int daysRequested) {
        int currentBalance = employee.getLeaveBalance();
        if (daysRequested <= currentBalance) {
            int remainingBalance = currentBalance - daysRequested;
            System.out.println("Remaining leave balance: " + remainingBalance);
        } else {
            System.out.println("Insufficient leave balance.");
        }
        
    }

    // Method to process the leave request
    public boolean processRequest(){
        System.out.println("Processing generic leave request with ID: " + requestId);
        return true;
    }
}