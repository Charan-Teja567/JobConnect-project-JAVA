public class Job {

    int id;
    String title;
    String company;
    String location;

    Job(int id, String title, String company, String location) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
    }

    void display() {
        System.out.println("Job ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Company: " + company);
        System.out.println("Location: " + location);
        System.out.println("---------------------------");
    }
}