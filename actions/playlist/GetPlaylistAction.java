package actions.playlist;

import domain.facade.EducationFacade;
import dto.playlist.PlaylistDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.PlaylistService;
import service.UserService;

import java.util.Set;

public class GetPlaylistAction extends ActionSupport {
    private EducationFacade educationFacade;
    private PlaylistService playlistService;
    private Set<PlaylistDto> playlists;

    public String index() {
        try {
            playlists = playlistService.getPlaylists(educationFacade.getCurrentEducation().getId());
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
        return SUCCESS;
    }

    @Inject
    public void setPlaylistService(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }

    public Set<PlaylistDto> getPlaylists() {
        return playlists;
    }

    public void setPlaylists(Set<PlaylistDto> playlists) {
        this.playlists = playlists;
    }
}