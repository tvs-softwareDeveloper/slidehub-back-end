package dto;

import dto.screen.ScreenDto;

public class RaspberryDto {

    private Integer id;
    private String name;
    private String connectionCode;
    private Integer port;
    private String serialId;
    private ScreenDto screen;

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

    public String getConnectionCode() {
        return connectionCode;
    }

    public void setConnectionCode(String connectionCode) {
        this.connectionCode = connectionCode;
    }

    public String getSerialId() {
        return serialId;
    }

    public void setSerialId(String serialId) {
        this.serialId = serialId;
    }

    public Integer getPort() {
        return port;
    }

    public ScreenDto getScreen() {
        return screen;
    }

    public void setScreen(ScreenDto screen) {
        this.screen = screen;
    }

    public void setPort(Integer port) {
        this.port = port;
    }


}
