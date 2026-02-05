package jobportal;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/freelancers")
public class FreelancerController {

    private final FreelancerService service;

    public FreelancerController(FreelancerService service) {
        this.service = service;
    }

    // GET /api/freelancers?q=ali&skill=java&sort=rateDesc
    @GetMapping
    public List<Freelancer> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) String sort
    ) {
        return service.list(q, skill, sort);
    }

    // POST /api/freelancers
    // { "fullName":"Ali Khan","email":"ali@mail.com","skill":"Java","hourlyRate":15 }
    @PostMapping
    public Freelancer create(@RequestBody Freelancer freelancer) {
        return service.create(freelancer);
    }
}
