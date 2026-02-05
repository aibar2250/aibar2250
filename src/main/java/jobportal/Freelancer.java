package jobportal;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "freelancers")
public class Freelancer extends Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "skill")
    private String skill;

    @Column(name = "hourly_rate")
    private double hourlyRate;

    public Freelancer() {}

    public Freelancer(String fullName, String email, String skill, double hourlyRate) {
        super(fullName, email);
        this.skill = skill;
        this.hourlyRate = hourlyRate;
    }

    public Long getId() { return id; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }

    @Override
    public String toString() {
        return "Freelancer{id=" + id + ", " + super.toString() +
                ", skill='" + skill + "', hourlyRate=" + hourlyRate + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Freelancer)) return false;
        Freelancer that = (Freelancer) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
