package coupling;

import com.fasterxml.jackson.annotation.JsonBackReference;
import domain.JiraLeaderboard;
import domain.Slide;
import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name = "slide_jira_widget")
public class SlideJiraWidget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="color")
    private String color;

    @Column(name="title")
    private String title;

    //    // data uit Jira
    @OneToMany(mappedBy="parentWidget", cascade=CascadeType.ALL, orphanRemoval=true)
    private List<JiraLeaderboard> leaderboard = new ArrayList<>();


    @Column(name="total_storypoints")
    private Integer totalStoryPoints;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slide_id")
    @JsonBackReference
    private Slide parentSlide;

    public SlideJiraWidget() {}

    public SlideJiraWidget(String color, String title, List<JiraLeaderboard> leaderboard, Integer totalStoryPoints,  Slide parentSlide) {
        this.color = color;
        this.title = title;
        this.leaderboard = leaderboard;
        this.totalStoryPoints = totalStoryPoints;
        this.parentSlide = parentSlide;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof SlideJiraWidget that)) return false;
        return Objects.equals(id, that.id) && Objects.equals(color, that.color) && Objects.equals(title, that.title) && Objects.equals(totalStoryPoints, that.totalStoryPoints) && Objects.equals(parentSlide, that.parentSlide);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, color, title, totalStoryPoints, parentSlide);
    }

    @Override
    public String toString() {
        return "SlideJiraWidget{" +
                "id=" + id +
                ", color='" + color + '\'' +
                ", title='" + title + '\'' +
                ", totalStoryPoints=" + totalStoryPoints +
                ", parentSlide=" + parentSlide +
                '}';
    }



    // getters en setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<JiraLeaderboard> getLeaderboard() { return leaderboard; }
    public void setLeaderboard(List<JiraLeaderboard> leaderboard) { this.leaderboard = leaderboard; }

    public Integer getTotalStoryPoints() { return totalStoryPoints; }
    public void setTotalStoryPoints(Integer totalStoryPoints) { this.totalStoryPoints = totalStoryPoints; }

    public Slide getParentSlide() { return parentSlide; }
    public void setParentSlide(Slide parentSlide) { this.parentSlide = parentSlide; }
}
