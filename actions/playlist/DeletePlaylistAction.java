package actions.playlist;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.PlaylistService;
public class DeletePlaylistAction extends ActionSupport {
    private PlaylistService playlistService;
    private Integer playlistId;

    public String delete() {
        try{
            if (playlistId == null) {
                System.out.println("playlistId is null!");
                return ERROR;
            }
            playlistService.deletePlaylist(playlistId);
        } catch (Exception e){
            e.printStackTrace();
            return ERROR;
        }
        return SUCCESS;
    }

    @Inject
    public void setPlaylistService(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }
    public Integer getPlaylistId() {
        return playlistId;
    }
    public void setPlaylistId(Integer playlistId) {
        this.playlistId = playlistId;
    }
}