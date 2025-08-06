public class Task {
    private String description;
    private boolean isCompleted;

    public Task (String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public boolean isCompleted() {
        return this.isCompleted;
    }

    public void markAsCompleted() {
        this.isCompleted = true;
    }
}
