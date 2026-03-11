import java.util.*;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();
    private int idCounter = 1;

    public void createIssue(Scanner sc) {

        System.out.print("Enter issue title: ");
        String title = sc.nextLine();

        System.out.print("Enter priority (LOW/MEDIUM/HIGH): ");
        String priorityInput = sc.nextLine().toUpperCase();

        Priority priority;

        try {
            priority = Priority.valueOf(priorityInput);
        } catch (Exception e) {
            System.out.println("Invalid priority. Defaulting to LOW.");
            priority = Priority.LOW;
        }

        Issue issue = new Issue(idCounter++, title, priority);
        issues.add(issue);

        System.out.println("Issue created successfully!");
    }

    public void viewIssues() {

        if (issues.isEmpty()) {
            System.out.println("No issues found.");
            return;
        }

        System.out.println("\n------------------------------------------------------------");
        System.out.printf("%-5s %-20s %-10s %-12s\n", "ID", "TITLE", "PRIORITY", "STATUS");
        System.out.println("------------------------------------------------------------");

        for (Issue issue : issues) {
            System.out.printf("%-5d %-20s %-10s %-12s\n",
                    issue.id,
                    issue.title,
                    issue.priority,
                    issue.status);
        }

        System.out.println("------------------------------------------------------------");
    }

    public void searchIssue(Scanner sc) {

        System.out.print("Enter issue ID: ");
        int id = sc.nextInt();

        for (Issue issue : issues) {
            if (issue.id == id) {
                System.out.println(issue);
                return;
            }
        }

        System.out.println("Issue not found.");
    }

    public void updateIssue(Scanner sc) {

        System.out.print("Enter issue ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter new status (OPEN / IN_PROGRESS / RESOLVED / CLOSED): ");
        String statusInput = sc.nextLine().toUpperCase();

        try {

            Status newStatus = Status.valueOf(statusInput);

            for (Issue issue : issues) {
                if (issue.id == id) {
                    issue.status = newStatus;
                    System.out.println("Issue updated successfully.");
                    return;
                }
            }

            System.out.println("Issue not found.");

        } catch (Exception e) {

            System.out.println("Invalid status value.");
        }
    }

    public void deleteIssue(Scanner sc) {

        System.out.print("Enter issue ID: ");
        int id = sc.nextInt();

        Iterator<Issue> it = issues.iterator();

        while (it.hasNext()) {

            Issue issue = it.next();

            if (issue.id == id) {
                it.remove();
                System.out.println("Issue deleted successfully.");
                return;
            }
        }

        System.out.println("Issue not found.");
    }

    public void filterIssuesByStatus(Scanner sc) {

        System.out.print("Enter status to filter (OPEN / IN_PROGRESS / RESOLVED / CLOSED): ");
        String statusInput = sc.nextLine().toUpperCase();

        try {

            Status filterStatus = Status.valueOf(statusInput);

            boolean found = false;

            System.out.println("\n------------------------------------------------------------");
            System.out.printf("%-5s %-20s %-10s %-12s\n", "ID", "TITLE", "PRIORITY", "STATUS");
            System.out.println("------------------------------------------------------------");

            for (Issue issue : issues) {

                if (issue.status == filterStatus) {
                    System.out.printf("%-5d %-20s %-10s %-12s\n",
                            issue.id,
                            issue.title,
                            issue.priority,
                            issue.status);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No issues found with that status.");
            }

            System.out.println("------------------------------------------------------------");

        } catch (Exception e) {

            System.out.println("Invalid status.");
        }
    }
}