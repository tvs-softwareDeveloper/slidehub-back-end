package dto;

import domain.Vacation;

public class VacationDTO {
    private Integer id;
    private String name;
    private String startsAt;
    private String endsAt;
    private Integer educationId;

    public VacationDTO(Vacation vacation) {
        this.id = vacation.getId();
        this.name = vacation.getName();
        this.startsAt = vacation.getStartsAt().toString();
        this.endsAt = vacation.getEndsAt().toString();

        var education = vacation.getParentEducation();

        if (education != null) {
            this.educationId = education.getId();
        }
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(String startsAt) {
        this.startsAt = startsAt;
    }

    public String getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(String endsAt) {
        this.endsAt = endsAt;
    }

    public Integer getEducationId() {
        return educationId;
    }

    public void setEducationId(Integer educationId) {
        this.educationId = educationId;
    }
}
