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

    @GetMapping
    public List<Freelancer> list(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) String sort
    ) {
        return service.list(q, skill, sort);
    }

    @PostMapping
    public Freelancer create(@RequestBody Freelancer freelancer) {
        return service.create(freelancer);
    }
}
