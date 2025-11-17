package domain;

import coupling.SlideJiraWidget;
import jakarta.persistence.*;

@Entity
@Table(name = "jira_leaderboard_entry")
public class JiraLeaderboard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="name")
    private String name;

    @Column(name="story_points")
    private Integer storyPoints;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="widget_id")
    private SlideJiraWidget parentWidget;

    public JiraLeaderboard(SlideJiraWidget parentWidget, String name, Integer storyPoints) {
        this.parentWidget = parentWidget;
        this.name = name;
        this.storyPoints = storyPoints;
    }

    public JiraLeaderboard() {

    }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public Integer getStoryPoints() { return storyPoints; }
    public void setStoryPoints(Integer storyPoints) { this.storyPoints = storyPoints; }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public SlideJiraWidget getParentWidget() {
        return parentWidget;
    }

    public void setParentWidget(SlideJiraWidget parentWidget) {
        this.parentWidget = parentWidget;
    }
}
