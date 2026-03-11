import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        IssueService service = new IssueService();

        System.out.println("====================================");
        System.out.println(" Welcome to Issue Tracker Backend ");
        System.out.println(" A simple developer issue tracking system ");
        System.out.println("====================================");

        while (true) {

            System.out.println("\n===== Issue Tracker System =====");
            System.out.println("1 Create Issue");
            System.out.println("2 View Issues");
            System.out.println("3 Search Issue");
            System.out.println("4 Update Issue Status");
            System.out.println("5 Delete Issue");
            System.out.println("6 Filter Issues by Status");
            System.out.println("7 Exit");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    service.createIssue(sc);
                    break;

                case 2:
                    service.viewIssues();
                    break;

                case 3:
                    service.searchIssue(sc);
                    break;

                case 4:
                    service.updateIssue(sc);
                    break;

                case 5:
                    service.deleteIssue(sc);
                    break;

                case 6:
                    service.filterIssuesByStatus(sc);
                    break;

                case 7:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}