package ua.example.model;

public class Employee {
    private int id;
    private String lastName;
    private String firstName;
    private String position;
    private Integer departmentId;

    public Employee() {}

    public Employee(int id, String lastName, String firstName, String position, Integer departmentId) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.departmentId = departmentId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getLastName() { return lastName; }
    public void setLastName(String ln) { this.lastName = ln; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String fn) { this.firstName = fn; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public Integer getDepartmentId() { return departmentId; }
    public void setDepartmentId(Integer departmentId) { this.departmentId = departmentId; }

    @Override
    public String toString() {
        return "Employee{id=" + id + ", lastName='" + lastName +
                "', firstName='" + firstName + "', position='" + position +
                "', departmentId=" + departmentId + "}";
    }
}
