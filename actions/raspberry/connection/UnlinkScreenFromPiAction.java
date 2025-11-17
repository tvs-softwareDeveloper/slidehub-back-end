package actions.raspberry.connection;
import com.jcraft.jsch.JSchException;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;
public class UnlinkScreenFromPiAction extends ActionSupport {
    private RaspberryService raspberryService;
    private Integer id;
    public String edit() throws JSchException {
        raspberryService.unlinkScreenFromRaspberry(id);
        return SUCCESS;
    }
    public RaspberryService getRaspberryService() {
        return raspberryService;
    }
    @Inject
    public void setRaspberryService(RaspberryService raspberryService) {
        this.raspberryService = raspberryService;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}