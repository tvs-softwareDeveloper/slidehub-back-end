package actions.user;

import domain.facade.EducationFacade;
import dto.UserDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.UserService;

import java.util.Set;

public class GetAllUsersAction extends ActionSupport {
    private UserService userService;
    private EducationFacade educationFacade;
    private Set<UserDto> users;

    public String index() {
        try {
            users = userService.getUsers(educationFacade.getCurrentEducation().getId());
            return SUCCESS;
        } catch (Exception e) {
            return ERROR;
        }
    }

    public Set<UserDto> getUsers() {
        return users;
    }

    public void setUsers(Set<UserDto> users) {
        this.users = users;
    }

    @Inject
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }
}
