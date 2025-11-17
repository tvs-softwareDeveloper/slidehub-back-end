package actions.education;
import dto.EducationDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.EducationService;

import java.util.Set;

public class GetEducationAction extends ActionSupport {

    private EducationService educationService;
    private Set<EducationDto> educations;
    public String index() {
        educations = educationService.getAllEducations();
        return "success";
    }

    public Set<EducationDto> getEducations() {
        return educations;
    }

    public void setEducations(Set<EducationDto> educations) {
        this.educations = educations;
    }

    @Inject
    public void setEducationService(EducationService educationService) {
        this.educationService = educationService;
    }
}