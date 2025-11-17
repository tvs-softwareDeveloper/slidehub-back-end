package actions.education;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.EducationService;
public class EditEducationAction extends ActionSupport {
    private Integer id;
    private String educationName;
    private EducationService educationService;

    public String edit() {
        educationService.editEducation(id,educationName);
        return "success";
    }
    public String getEducationName() {
        return educationName;
    }
    public void setEducationName(String educationName) {
        this.educationName = educationName;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public EducationService getEducationService() {
        return educationService;
    }
    @Inject
    public void setEducationService(EducationService educationService) {
        this.educationService = educationService;
    }
}