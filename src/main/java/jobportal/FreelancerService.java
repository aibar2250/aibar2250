package jobportal;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class FreelancerService {

    private final FreelancerRepository repo;

    public FreelancerService(FreelancerRepository repo) {
        this.repo = repo;
    }

    public Freelancer create(Freelancer freelancer) {
        return repo.save(freelancer);
    }

    public List<Freelancer> list(String q, String skill, String sort) {
        List<Freelancer> list = repo.findAll();

        if (q != null && !q.isBlank()) {
            String query = q.toLowerCase();
            list = list.stream()
                    .filter(f -> f.getFullName() != null && f.getFullName().toLowerCase().contains(query))
                    .toList();
        }

        if (skill != null && !skill.isBlank()) {
            String s = skill.toLowerCase();
            list = list.stream()
                    .filter(f -> f.getSkill() != null && f.getSkill().toLowerCase().contains(s))
                    .toList();
        }

        if ("rateAsc".equalsIgnoreCase(sort)) {
            list = list.stream()
                    .sorted(Comparator.comparingDouble(Freelancer::getHourlyRate))
                    .toList();
        } else if ("rateDesc".equalsIgnoreCase(sort)) {
            list = list.stream()
                    .sorted(Comparator.comparingDouble(Freelancer::getHourlyRate).reversed())
                    .toList();
        }

        return list;
    }
}
