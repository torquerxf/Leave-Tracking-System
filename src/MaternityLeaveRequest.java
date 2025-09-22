public class MaternityLeaveRequest extends LeaveRequest {
    private String expectedDueDate;

    public MaternityLeaveRequest(int requestId, Employee employee, String startDate, String endDate, String expectedDueDate) {
        super(requestId, employee, startDate, endDate, "Maternity Leave");
        this.expectedDueDate = expectedDueDate;
    }

    // Additional methods specific to MaternityLeaveRequest
    public String getExpectedDueDate() {
        return expectedDueDate;
    }
    public void setExpectedDueDate(String expectedDueDate) {
        this.expectedDueDate = expectedDueDate;
    }

    @Override
    public boolean processRequest(){
        System.out.println("Maternity leave request approved. Expected due date: " + expectedDueDate);
        return true;
    }
}