package actions.playlist;

import domain.Playlist;
import domain.Slide;
import domain.facade.EducationFacade;
import dto.playlist.PlaylistDto;
import mapper.PlaylistMapper;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.PlaylistService;

import java.util.Set;

public class CreatePlaylistAction extends ActionSupport {
    private PlaylistService playlistService;
    private EducationFacade educationFacade;
    private Playlist playlist;
    private Set<Slide> slides;
    private String message;

    public String create() {
        try {
            PlaylistDto dto = PlaylistMapper.toDto(playlist, slides);
            playlistService.createPlaylist(dto, educationFacade.getCurrentEducation().getId());
            message = "Playlist succesvol aangemaakt!";
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "Fout bij opslaan: " + e.getMessage();
            return ERROR;
        }
    }

    @Inject
    public void setPlaylistService(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }

    public Playlist getPlaylist() {
        return playlist;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }

    public Set<Slide> getSlides() {
        return slides;
    }

    public void setSlides(Set<Slide> slides) {
        this.slides = slides;
    }
}