package coupling;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonBackReference;
import domain.Slide;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "slideVideos")
public class SlideVideos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name="id")
    private Integer id;

    @Column(nullable = false, name="name")
    private String name;

    @Column(nullable = false, name="videoUrl")
    private String videoUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(name = "slide_id")
    private Slide parentSlide;

    @Column(name="layer")
    private Integer layer;

    public SlideVideos(String name, String videoUrl, Slide parentSlide, Integer layer) {
        this.name = name;
        this.videoUrl = videoUrl;
        this.parentSlide = parentSlide;
        this.layer = layer;
    }

    public SlideVideos() {}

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

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public Slide getParentSlide() {
        return parentSlide;
    }

    public void setParentSlide(Slide parentSlide) {
        this.parentSlide = parentSlide;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SlideVideos that = (SlideVideos) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(videoUrl, that.videoUrl) && Objects.equals(parentSlide, that.parentSlide) && Objects.equals(layer, that.layer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, videoUrl, parentSlide, layer);
    }

    @Override
    public String toString() {
        return "SlideVideos{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", videoUrl='" + videoUrl + '\'' +
                ", parentSlide=" + parentSlide +
                ", layer=" + layer +
                '}';
    }

    public Integer getLayer() {
        return layer;
    }

    public void setLayer(Integer layer) {
        this.layer = layer;
    }
}