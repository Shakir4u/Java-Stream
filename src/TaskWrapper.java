
public class TaskWrapper {
    private String id;
    private String department;
    private String status;
    private String executionTime;
    private String executedAt;

    // Constructors
    public TaskWrapper() {}

    public TaskWrapper(String id, String department, String status, String amount, String timestamp) {
        this.id = id;
        this.department = department;
        this.status = status;
        this.executionTime = amount;
        this.executedAt = timestamp;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getExecutedAt() {
        return executedAt;
    }

    public void setExecutedAt(String executedAt) {
        this.executedAt = executedAt;
    }

    public String getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(String executionTime) {
        this.executionTime = executionTime;
    }

    @Override
    public String toString() {
        return "TaskWrapper{" +
                "id='" + id + '\'' +
                ", department='" + department + '\'' +
                ", status='" + status + '\'' +
                ", executionTime='" + executionTime + '\'' +
                ", executedAt='" + executedAt + '\'' +
                '}';
    }
}
