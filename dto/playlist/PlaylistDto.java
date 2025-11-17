package dto.playlist;
import dto.screen.ScreenListForRaspberry;
import dto.slide.SlideDto;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
public class PlaylistDto {
    private Integer id;
    private String name;
    private String description;

    private Set<ScreenListForRaspberry> screens = new HashSet<>();
    private Set<SlideDto> slides = new LinkedHashSet<>();

    public PlaylistDto() {}

    public PlaylistDto(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Set<ScreenListForRaspberry> getScreens() {
        return screens;
    }
    public void setScreens(Set<ScreenListForRaspberry> screens) {
        this.screens = screens;
    }
    public Set<SlideDto> getSlides() {
        return slides;
    }
    public void setSlides(Set<SlideDto> slides) {
        this.slides = slides;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}