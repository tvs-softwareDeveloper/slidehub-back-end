package actions.user;

import domain.User;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.inject.Inject;
import service.UserService;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

public class AuthenticateUserAction extends ActionSupport {
    private UserService userService;
    private String username;
    private String password;

    public String create() {
        System.out.println("Start Authenticator: " + username);
        try {
            User user = userService.VerifyUser(getUsername(), getPassword());
            Map<String, Object> responseMap = new HashMap<>();

            if (user != null) {
                responseMap.put("success", true);
            } else {
                responseMap.put("success", false);
            }

            HttpServletResponse response = ServletActionContext.getResponse();
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");

            ObjectMapper mapper = new ObjectMapper();
            mapper.writeValue(response.getWriter(), responseMap);

            return null;
        } catch (Exception e) {
            System.err.println("Error authenticating: " + e.getMessage());
        }
        return SUCCESS;
    }

    @Inject
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}