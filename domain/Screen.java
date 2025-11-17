package domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "screen")
public class Screen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name", unique = true)
    private String name;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "education_id")
    private Education parentEducation;

    @Column(name = "connection_code")
    private String connectionCode;

    @OneToOne
    @JoinColumn(name = "raspberry_id")
    private Raspberry raspberry;

    @ManyToMany(fetch = FetchType.LAZY, cascade = CascadeType.MERGE )
    @JoinTable(
            name = "screen_slide",
            joinColumns = @JoinColumn(name = "screen_id"),
            inverseJoinColumns = @JoinColumn(name = "slide_id")
    )
    private Set<Slide> screenSlides = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "playlist_id")
    private Playlist playlist;


    public Screen(String name, String description){
        this.name = name;
        this.description = description;
    }

    public Screen(){}


    public Set<Slide> RefreshSlideList() {
        if (Objects.isNull(screenSlides)) {
            screenSlides = new HashSet<>();
        }
        return screenSlides;
    }

    @Override
    public String toString() {
        return "Screen{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Screen screen = (Screen) o;
        return Objects.equals(id, screen.id) && Objects.equals(name, screen.name) && Objects.equals(description, screen.description) && Objects.equals(parentEducation, screen.parentEducation);
    }


    @Override
    public int hashCode() {
        return Objects.hash(id, name, description);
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Education getParentEducation() {
        return parentEducation;
    }

    public void setParentEducation(Education parentEducation) {
        this.parentEducation = parentEducation;
    }

    public Set<Slide> getScreenSlides() {
        return screenSlides;
    }

    public void setScreenSlides(Set<Slide> slides) {
        this.screenSlides = slides;
    }

    public String getConnectionCode() {
        return connectionCode;
    }

    public void setConnectionCode(String connectionCode) {
        this.connectionCode = connectionCode;
    }

    public Raspberry getRaspberry() {
        return raspberry;
    }

    public void setRaspberry(Raspberry raspberry) {
        this.raspberry = raspberry;
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }
}
