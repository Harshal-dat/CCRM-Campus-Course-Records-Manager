package edu.ccrm.domain;

public class Instructor extends Person {
    private String employeeId;
    private String department;

    public Instructor(String id, String employeeId, Name fullName, String email, String department) {
        super(id, fullName, email);
        this.employeeId = employeeId;
        this.department = department;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; touch(); }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; touch(); }

    @Override
    public String getRole() { return "Instructor"; }

    @Override
    public String getDisplayId() { return employeeId; }
}


