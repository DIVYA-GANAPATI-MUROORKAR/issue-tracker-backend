import java.time.LocalDateTime;

public class Issue {

    int id;
    String title;
    Priority priority;
    Status status;
    LocalDateTime createdAt;

    public Issue(int id, String title, Priority priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.status = Status.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    public String toString() {
        return "ID: " + id +
                " | Title: " + title +
                " | Priority: " + priority +
                " | Status: " + status +
                " | Created: " + createdAt;
    }
}