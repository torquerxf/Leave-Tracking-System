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
}