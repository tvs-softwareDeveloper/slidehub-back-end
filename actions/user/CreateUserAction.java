package actions.user;

import domain.User;
import dto.UserDto;
import org.apache.struts2.inject.Inject;
import service.UserService;
import org.apache.struts2.ActionSupport;

public class CreateUserAction extends ActionSupport {
    private UserService userService;
    private UserDto userDto;

    public String create() {
        try {
            User currentUser = userService.getCurrentUser();

            if (!currentUser.getRole().equals("admin") && userDto.getRole().equals("admin")) {
                return ERROR;
            }

            var user = new User();

            user.setUsername(userDto.getUsername());
            user.setEmail(userDto.getEmail());
            user.setPassword(userDto.getPassword());
            user.setRole(userDto.getRole());

            userService.createUser(user, userDto.getEducationId());
            return SUCCESS;
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
            return ERROR;
        }
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }

    public UserService getUserService() {
        return userService;
    }

    @Inject
    public void setUserService(UserService userService) {
        this.userService = userService;
    }
}
