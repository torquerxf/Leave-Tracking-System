public class SickLeaveRequest extends LeaveRequest {
    private boolean medicalCertificateProvided;

    public SickLeaveRequest(int requestId, Employee employee, String startDate, String endDate, boolean medicalCertificateProvided) {
        super(requestId, employee, startDate, endDate, "Sick Leave");
        this.medicalCertificateProvided = medicalCertificateProvided;
    }

    // Additional methods specific to SickLeaveRequest
    public boolean isMedicalCertificateProvided() {
        return medicalCertificateProvided;
    }
    public void setMedicalCertificateProvided(boolean medicalCertificateProvided) {
        this.medicalCertificateProvided = medicalCertificateProvided;
    }
    public boolean getMedicalCertificateProvided() {
        return medicalCertificateProvided;
    }
    public int getDuration() {
        String[] startParts = getStartDate().split("-");
        String[] endParts = getEndDate().split("-");

        int startDay = Integer.parseInt(startParts[2]);
        int endDay = Integer.parseInt(endParts[2]);

        return endDay - startDay + 1; // Inclusive of both start and end days
    }

    @Override
    public boolean processRequest(){
        if (!medicalCertificateProvided && getDuration() > 2) {
            System.out.println("Sick leave request denied due to lack of medical certificate for more than 2 days.");
            return false;
        } else {
            System.out.println("Sick leave request approved.");
            return true;
        }
    }
}