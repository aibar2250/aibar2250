package jobportal;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class JobService {

    private final JobRepository repo;

    public JobService(JobRepository repo) {
        this.repo = repo;
    }

    public Job create(Job job) {
        return repo.save(job);
    }

    public List<Job> list(String q, Double minBudget, String sort) {
        List<Job> jobs = repo.findAll();

        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            jobs = jobs.stream()
                    .filter(j -> j.getTitle() != null && j.getTitle().toLowerCase().contains(query))
                    .toList();
        }

        if (minBudget != null) {
            jobs = jobs.stream()
                    .filter(j -> j.getBudget() >= minBudget)
                    .toList();
        }

        if ("budgetAsc".equalsIgnoreCase(sort)) {
            jobs = jobs.stream()
                    .sorted(Comparator.comparingDouble(Job::getBudget))
                    .toList();
        } else if ("budgetDesc".equalsIgnoreCase(sort)) {
            jobs = jobs.stream()
                    .sorted(Comparator.comparingDouble(Job::getBudget).reversed())
                    .toList();
        }

        return jobs;
    }
}
