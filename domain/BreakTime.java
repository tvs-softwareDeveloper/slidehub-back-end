package domain;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "break_time")
public class BreakTime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "starts_at", nullable = false)
    private LocalTime startsAt;

    @Column(name = "ends_at", nullable = false)
    private LocalTime endsAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "education_id", nullable = false)
    private Education parentEducation;

    public BreakTime(Integer id, LocalTime startsAt, LocalTime endsAt, Education parentEducation) {
        this.id = id;
        this.startsAt = startsAt;
        this.endsAt = endsAt;
        this.parentEducation = parentEducation;
    }

    public BreakTime() {}

    @Override
    public String toString() {
        return "BreakTime{id=" + id + ", startsAt='" + startsAt + "', endsAt='" + endsAt + "'}";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalTime getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(LocalTime startsAt) {
        this.startsAt = startsAt;
    }

    public LocalTime getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(LocalTime endsAt) {
        this.endsAt = endsAt;
    }

    public Education getParentEducation() {
        return parentEducation;
    }

    public void setParentEducation(Education parentEducation) {
        this.parentEducation = parentEducation;
    }
}