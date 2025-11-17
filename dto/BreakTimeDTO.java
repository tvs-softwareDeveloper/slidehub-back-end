package dto;

public class BreakTimeDTO {
    private Integer id;
    private String startsAt;
    private String endsAt;
    private Integer parentEducationId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(String endsAt) {
        this.endsAt = endsAt;
    }

    public String getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(String startsAt) {
        this.startsAt = startsAt;
    }

    public Integer getParentEducationId() {
        return parentEducationId;
    }

    public void setParentEducationId(Integer parentEducationId) {
        this.parentEducationId = parentEducationId;
    }
}
