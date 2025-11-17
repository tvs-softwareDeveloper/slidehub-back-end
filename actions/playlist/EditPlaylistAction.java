package actions.playlist;
import domain.Playlist;
import domain.Slide;
import dto.playlist.PlaylistDto;
import mapper.PlaylistMapper;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.PlaylistService;
import java.util.Set;


public class EditPlaylistAction extends ActionSupport {

    @Inject
    private PlaylistService playlistService;
    private Playlist playlist;
    private Set<Slide> slides;
    private Integer playlistId;

    public String update() {
        try {
            PlaylistDto dto = PlaylistMapper.toDto(playlist, slides);
            playlistService.editPlaylist(playlistId, dto);
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            addActionError("Fout bij updaten: " + e.getMessage());
            return ERROR;
        }
    }

    public Playlist getPlaylist() { return playlist; }
    public void setPlaylist(Playlist playlist) { this.playlist = playlist; }
    public Set<Slide> getSlides() { return slides; }
    public void setSlides(Set<Slide> slides) { this.slides = slides; }
    public Integer getPlaylistId() { return playlistId; }
    public void setPlaylistId(Integer playlistId) { this.playlistId = playlistId; }
}
