package actions.user;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.apache.struts2.ServletActionContext;
import service.UserService;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;

import java.util.Enumeration;

import static service.UserService.currentUserThreadLocal;

public class LogoutUserAction extends ActionSupport {

    private UserService userService;

    @Inject
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    // Debug: Print alle sessie-attributen
    private void printSessionAttributes(HttpSession session, String moment) {
        System.out.println("[LogoutUserAction] Sessie-attributen (" + moment + "):");

        Enumeration<String> attributeNames = session.getAttributeNames();
        if (!attributeNames.hasMoreElements()) {
            System.out.println("[LogoutUserAction] Geen attributen aanwezig in sessie.");
        }

        while (attributeNames.hasMoreElements()) {
            String attrName = attributeNames.nextElement();
            Object attrValue = session.getAttribute(attrName);
            System.out.println("  - " + attrName + ": " + attrValue);
        }
    }

    public void clearCurrentUser() {
        System.out.println("[LogoutUserAction] clearCurrentUser() aangeroepen");

        HttpServletRequest request = ServletActionContext.getRequest();
        if (request != null) {
            System.out.println("[LogoutUserAction] HttpServletRequest gevonden");

            HttpSession session = request.getSession(false);
            if (session != null) {
                System.out.println("[LogoutUserAction] HttpSession gevonden");

                Object currentUserId = session.getAttribute("currentUserId");
                if (currentUserId != null) {
                    System.out.println("[LogoutUserAction] currentUserId gevonden in sessie: " + currentUserId);
                } else {
                    System.out.println("[LogoutUserAction] Geen currentUserId gevonden in sessie");
                }

                printSessionAttributes(session, "voor verwijderen");

                session.removeAttribute("currentUserId");
                System.out.println("[LogoutUserAction] currentUserId verwijderd uit sessie");

                printSessionAttributes(session, "na verwijderen");
            } else {
                System.out.println("[LogoutUserAction] Geen sessie gevonden");
            }
        } else {
            System.out.println("[LogoutUserAction] Geen HttpServletRequest gevonden");
        }

        currentUserThreadLocal.remove();
        System.out.println("[LogoutUserAction] currentUserThreadLocal verwijderd");
    }

    // Het uitlogproces
    public String create() {
        System.out.println("[LogoutUserAction] create() aangeroepen");

        try {
            clearCurrentUser();  // Verwijder de gebruiker uit de sessie
            System.out.println("[LogoutUserAction] clearCurrentUser() succesvol uitgevoerd");

            return SUCCESS;
        } catch (Exception e) {
            System.out.println("[LogoutUserAction] Fout tijdens uitvoeren van logout:");
            e.printStackTrace();

            return ERROR;
        }
    }
}
