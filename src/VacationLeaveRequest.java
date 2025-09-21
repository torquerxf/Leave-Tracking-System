public class VacationLeaveRequest extends LeaveRequest {
    private String destination;

    public VacationLeaveRequest(int requestId, Employee employee, String startDate, String endDate, String destination) {
        super(requestId, employee, startDate, endDate, "Vacation");
        this.destination = destination;
    }

    // Additional methods specific to VacationLeaveRequest
    public String getDestination() {
        return destination;
    }
    public void setDestination(String destination) {
        this.destination = destination;
    }
}