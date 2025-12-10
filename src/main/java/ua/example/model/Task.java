package ua.example.model;

public class Task {
    private int id;
    private String description;
    private Integer employeeId;

    public Task() {}

    public Task(int id, String description, Integer employeeId) {
        this.id = id;
        this.description = description;
        this.employeeId = employeeId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getEmployeeId() { return employeeId; }
    public void setEmployeeId(Integer employeeId) { this.employeeId = employeeId; }

    @Override
    public String toString() {
        return "Task{id=" + id + ", description='" + description +
                "', employeeId=" + employeeId + "}";
    }
}
