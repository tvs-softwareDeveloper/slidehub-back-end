package actions.screen;

import domain.Screen;
import domain.Playlist;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.ScreenService;

public class UpdateScreenPlaylistAction extends ActionSupport {
    private ScreenService screenService;
    private Integer screenId;
    private Integer playlistId;

    public String update() {
        try {
            screenService.assignPlaylistToScreen(screenId, playlistId);
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    @Inject
    public void setScreenService(ScreenService screenService) {
        this.screenService = screenService;
    }    public void setScreenId(Integer screenId) { this.screenId = screenId; }
    public void setPlaylistId(Integer playlistId) { this.playlistId = playlistId; }
}