package actions.user;

import domain.User;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.UserService;

public class EditUserAction extends ActionSupport {
    private UserService userService;
    private User user;

    public String edit() {
        try {
            User currentUser = userService.getCurrentUser();

            if (!currentUser.getRole().equals("admin") && user.getRole().equals("admin")) {
                return ERROR;
            }

            userService.editUser(user);
            return SUCCESS;
        } catch (Exception e) {
            return ERROR;
        }
    }

    public UserService getUserService() {
        return userService;
    }

    @Inject
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}