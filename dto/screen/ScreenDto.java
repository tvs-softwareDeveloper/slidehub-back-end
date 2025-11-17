package dto.screen;

import dto.playlist.PlaylistDto;

import java.util.Set;

public class ScreenDto {

    private Integer id;
    private String name;
    private String description;
    private Set<Integer> slideIds;  // Gebruik alleen de IDs van de slides
    private PlaylistDto playlist;

    public PlaylistDto getPlaylist() { return playlist; }

    public void setPlaylist(PlaylistDto playlist) { this.playlist = playlist; }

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

    public Set<Integer> getSlideIds() {
        return slideIds;
    }

    public void setSlideIds(Set<Integer> slideIds) {
        this.slideIds = slideIds;
    }

    public void setScreenSlides(Object o) {
    }
}
