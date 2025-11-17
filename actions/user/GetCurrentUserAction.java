package actions.user;

import domain.User;
import dto.UserDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.UserService;

public class GetCurrentUserAction extends ActionSupport {
    private UserService userService;
    private UserDto user;

    public String index() {
        System.out.println("GetCurrentUser gestart");
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser != null) {
                System.out.println("Gebruiker gevonden: " + currentUser.getUsername());
                setUser(new UserDto(currentUser));
                return SUCCESS;
            } else {
                System.out.println("Geen gebruiker ingelogd of gevonden");
                return ERROR;
            }
        } catch (Exception e) {
            System.out.println("Fout bij ophalen gebruiker: " + e.getMessage());
            e.printStackTrace();
            return ERROR;
        }
    }

    public UserDto getUser() {
        return user;
    }

    public void setUser(UserDto user) {
        this.user = user;
    }

    @Inject
    public void setUserService(UserService userService) {
        this.userService = userService;
    }
}