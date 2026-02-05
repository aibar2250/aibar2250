package jobportal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class ConsoleMenu implements CommandLineRunner {

    private final JobService jobService;
    private final FreelancerService freelancerService;
    private final FreelancerRepository freelancerRepository;

    public ConsoleMenu(JobService jobService,
                       FreelancerService freelancerService,
                       FreelancerRepository freelancerRepository) {
        this.jobService = jobService;
        this.freelancerService = freelancerService;
        this.freelancerRepository = freelancerRepository;
    }

    @Override
    public void run(String... args) {
        // ✅ добавляем стартовые данные только 1 раз
        jobService.create(new Job("Website", 500));
        jobService.create(new Job("Mobile App", 800));

        if (!freelancerRepository.existsByEmail("aidar@mail.com")) {
            freelancerService.create(new Freelancer("Aidar", "aidar@mail.com", "Java", 12));
        }

        if (!freelancerRepository.existsByEmail("dana@mail.com")) {
            freelancerService.create(new Freelancer("Dana", "dana@mail.com", "Design", 10));
        }

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
                === Job Portal Menu (Scanner) ===
                1) Add job
                2) Show jobs (sorted budgetDesc)
                3) Filter jobs by min budget
                4) Add freelancer
                5) Show freelancers (sorted rateDesc)
                0) Exit
                """);

            System.out.print("Choose: ");
            String input = sc.nextLine().trim();

            if (input.equals("0")) break;

            switch (input) {
                case "1" -> {
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Budget: ");
                    double budget = Double.parseDouble(sc.nextLine());
                    Job saved = jobService.create(new Job(title, budget));
                    System.out.println("Saved: " + saved);
                }
                case "2" -> jobService.list(null, null, "budgetDesc").forEach(System.out::println);
                case "3" -> {
                    System.out.print("Min budget: ");
                    double min = Double.parseDouble(sc.nextLine());
                    jobService.list(null, min, "budgetDesc").forEach(System.out::println);
                }
                case "4" -> {
                    System.out.print("Full name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Skill: ");
                    String skill = sc.nextLine();
                    System.out.print("Hourly rate: ");
                    double rate = Double.parseDouble(sc.nextLine());

                    if (freelancerRepository.existsByEmail(email)) {
                        System.out.println("ERROR: Freelancer with this email already exists!");
                    } else {
                        Freelancer saved = freelancerService.create(new Freelancer(name, email, skill, rate));
                        System.out.println("Saved: " + saved);
                    }
                }
                case "5" -> freelancerService.list(null, null, "rateDesc").forEach(System.out::println);
                default -> System.out.println("Unknown option.");
            }
        }
    }
}
