package actions.education;

import domain.Education;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.EducationService;

public class CreateEducationAction extends ActionSupport {

    private EducationService educationService;
    private Education education;

    public String create(){
        try{
            educationService.createEducation(education);
            return "success";
        }
        catch (Exception e){
            e.printStackTrace();
            return "error";
        }
    }

    public Education getEducation() {
        return education;
    }

    public void setEducation(Education education) {
        this.education = education;
    }

    public EducationService getEducationService() {
        return educationService;
    }
    @Inject
    public void setEducationService(EducationService educationService) {
        this.educationService = educationService;
    }
}
