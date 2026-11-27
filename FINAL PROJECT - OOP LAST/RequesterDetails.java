public class RequesterDetails {
    // Encapsulation: Private company employee fields
    private String fullName;
    private String employeeId;
    private String department;

    public RequesterDetails(String fullName, String employeeId, String department) {
        this.fullName = fullName;
        this.employeeId = employeeId;
        this.department = department;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public String getFormattedSummary() {
        return fullName + " (ID: " + employeeId + " | Dept: " + department + ")";
    }
}
