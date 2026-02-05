package jobportal;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    private final JobService service;

    public JobController(JobService service) {
        this.service = service;
    }

    // GET /api/jobs?q=web&minBudget=300&sort=budgetDesc
    @GetMapping
    public List<Job> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) Double minBudget,
            @RequestParam(required = false) String sort
    ) {
        return service.list(q, minBudget, sort);
    }

    // POST /api/jobs
    // { "title": "Website", "budget": 500 }
    @PostMapping
    public Job create(@RequestBody Job job) {
        return service.create(job);
    }
}
