package domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import coupling.*;
import jakarta.persistence.*;
import java.util.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "slide")
public class Slide {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name="id")
    private Integer id;

    @Column(nullable = false, name="name")
    private String name;

    @Column(nullable = false, name="duration")
    private Integer duration;

    @Column(nullable = false, name="backgroundColor")
    private String backgroundColor;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentSlide", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<SlideTexts> slideTexts = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentSlide", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<SlideImage> slideImages = new ArrayList<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentSlide", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<SlideVideos> slideVideos = new ArrayList<>();

    @OneToOne(mappedBy = "parentSlide", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private SlideJiraWidget slideJiraWidget;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "education_id")
    @JsonBackReference
    private Education parentEducation;


    @ManyToMany(mappedBy = "screenSlides")
    @JsonBackReference
    private Set<Screen> assignedScreens = new HashSet<>();

    //nieuw toegevoegtd
    @ManyToMany(mappedBy = "slides")
    private Set<Playlist> playlists = new HashSet<>();

    @Column(name="is_template")
    private boolean isTemplate = false;

    public SlideJiraWidget getSlideJiraWidget() {
        return slideJiraWidget;
    }

    public void setSlideJiraWidget(SlideJiraWidget slideJiraWidget) {
        this.slideJiraWidget = slideJiraWidget;
    }

    public Slide(boolean isTemplate, String name, Integer duration, String backgroundColor, Education parentEducation, ArrayList<SlideTexts> slideTexts, ArrayList<SlideImage> slideImages, ArrayList<SlideVideos> slideVideos) {
        this.name = name;
        this.duration = duration;
        this.backgroundColor = backgroundColor;
        this.parentEducation = parentEducation;
        this.slideTexts = slideTexts;
        this.slideImages = slideImages;
        this.slideVideos = slideVideos;
        this.isTemplate = isTemplate;
    }

    public Slide(){}

    public Set<Screen> RefreshScreenList() {
        if (Objects.isNull(assignedScreens)) {
            assignedScreens = new HashSet<>();
        }
        return assignedScreens;
    }

    public Set<Playlist> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(Set<Playlist> playlists) {
        this.playlists = playlists;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Slide)) return false;
        Slide slide = (Slide) o;
        return id != null && id.equals(slide.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    public Boolean getIsTemplate() {
        return isTemplate;
    }

    public void setIsTemplate(Boolean isTemplate) {
        this.isTemplate = isTemplate;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public List<SlideTexts> getSlideTexts() {
        return slideTexts;
    }

    public void setSlideTexts(List<SlideTexts> slideTexts) {
        this.slideTexts = slideTexts;
    }

    public List<SlideImage> getSlideImages() {
        return slideImages;
    }

    public void setSlideImages(List<SlideImage> slideImages) {
        this.slideImages = slideImages;
    }

    public List<SlideVideos> getSlideVideos() {
        return slideVideos;
    }

    public void setSlideVideos(List<SlideVideos> slideVideos) {
        this.slideVideos = slideVideos;
    }

    public Education getParentEducation() {
        return parentEducation;
    }

    public void setParentEducation(Education parentEducation) {
        this.parentEducation = parentEducation;
    }

    public Set<Screen> getAssignedScreens() {
        return assignedScreens;
    }

    public void setAssignedScreens(Set<Screen> assignedScreens) {
        this.assignedScreens = assignedScreens;
    }

    @Override
    public String toString() {
        return "Slide{id=" + id + ", name='" + name + "', duration=" + duration + ", backgroundColor='" + backgroundColor + "'}";
    }
}