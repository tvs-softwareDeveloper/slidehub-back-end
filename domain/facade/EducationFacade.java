package domain.facade;

import domain.Education;
import org.apache.struts2.inject.Inject;
import service.UserService;

public class EducationFacade {
    private final UserService userService;

    @Inject
    public EducationFacade(UserService userService) {
        this.userService = userService;
    }

    /**
     * Returns the education entity of the current user
     * @return {@link Education} of the current logged-in {@link domain.User}
     */
    public Education getCurrentEducation() {
        return userService.getCurrentUser().getParentEducation();
    }
}
