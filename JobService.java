import java.util.ArrayList;

public class JobService {

    ArrayList<Job> jobs = new ArrayList<>();

    void addJob(Job job) {
        jobs.add(job);
        System.out.println("Job Added Successfully");
    }

    void viewJobs() {

        if (jobs.isEmpty()) {
            System.out.println("No Jobs Available");
            return;
        }

        for (Job j : jobs) {
            j.display();
        }
    }

    void applyJob(int id) {

        for (Job j : jobs) {

            if (j.id == id) {
                System.out.println("Applied Successfully for " + j.title);
                return;
            }

        }

        System.out.println("Job Not Found");
    }
}