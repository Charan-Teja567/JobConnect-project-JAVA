import java.util.Scanner;

public class JobConnectApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        JobService service = new JobService();

        while (true) {

            System.out.println("\n---- JobConnect Portal ----");
            System.out.println("1. Add Job");
            System.out.println("2. View Jobs");
            System.out.println("3. Apply Job");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("Enter Job ID:");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Job Title:");
                    String title = sc.nextLine();

                    System.out.println("Enter Company:");
                    String company = sc.nextLine();

                    System.out.println("Enter Location:");
                    String location = sc.nextLine();

                    Job job = new Job(id, title, company, location);

                    service.addJob(job);

                    break;

                case 2:

                    service.viewJobs();

                    break;

                case 3:

                    System.out.println("Enter Job ID to apply:");
                    int applyId = sc.nextInt();

                    service.applyJob(applyId);

                    break;

                case 4:

                    System.out.println("Thank You!");
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}