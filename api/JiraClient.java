package api;

import java.io.*;
import java.net.*;
import java.util.Base64;

public class JiraClient {

    private final String jiraUrl = "https://delphinity.atlassian.net/rest/api/3/search/jql";
    private final String email = "slidehub@delphinity.nl";
    // data van jira rest api komt binnen als string json
    public String getDoneIssuesJson() throws IOException {
//        String auth = email + ":" + apiToken;
//        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

        String jql = "project = SDV AND status IN ( \"Regression Testing\")";
        String jsonBody = "{ \"jql\": \"" + jql.replace("\"", "\\\"") + "\", "
                + "\"maxResults\": 100, "
                + "\"fields\": [\"assignee\",\"customfield_10026\"] }";


        URL url = new URL(jiraUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
//        conn.setRequestProperty("Authorization", "Basic " + encodedAuth);
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonBody.getBytes());
        }

        try (BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()))) {
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                response.append(line);
            }
            return response.toString();
        }
    }
}
