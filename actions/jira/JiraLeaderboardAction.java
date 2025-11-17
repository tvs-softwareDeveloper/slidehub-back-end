package actions.jira;

import service.JiraService;
import org.json.JSONObject;
import org.apache.struts2.ActionSupport;

public class JiraLeaderboardAction extends ActionSupport {

    private String jsonResponse; // String i.p.v JSONObject

    public String index() {
        try {
            JiraService service = new JiraService();
            JSONObject result = service.getTop10StudentsWithTotalJson();
            jsonResponse = result.toString(); // JSON als string
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            jsonResponse = "{\"error\": \"" + e.getMessage() + "\"}";
            return ERROR;
        }
    }

    public String getJsonResponse() {
        return jsonResponse;
    }
}
