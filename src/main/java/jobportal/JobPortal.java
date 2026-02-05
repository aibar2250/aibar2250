package jobportal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class JobPortal {

    private List<Job> jobs = new ArrayList<>();

    public void addJob(Job job) {
        jobs.add(job);
    }

    public List<Job> filterByMinBudget(double minBudget) {
        return jobs.stream()
                .filter(j -> j.getBudget() >= minBudget)
                .toList();
    }

    public List<Job> searchByTitle(String keyword) {
        return jobs.stream()
                .filter(j -> j.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    public List<Job> sortByBudgetDesc() {
        return jobs.stream()
                .sorted(Comparator.comparingDouble(Job::getBudget).reversed())
                .toList();
    }

    public List<Job> getAllJobs() {
        return jobs;
    }
}
