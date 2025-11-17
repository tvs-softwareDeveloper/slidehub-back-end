package dto.slide;

public class SlideImageDto {

    private Integer id;
    private String name;
    private Integer xPosition;
    private Integer yPosition;
    private Integer widthPercentage;
    private Integer heightPercentage;
    private String imageUrl;
    private Integer layer;
    private String base64;

    public Integer getLayer() {
        return layer;
    }

    public String getBase64() {
        return base64;
    }

    public void setBase64(String base64) {
        this.base64 = base64;
    }

    public void setLayer(Integer layer) {
        this.layer = layer;
    }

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

    public Integer getxPosition() {
        return xPosition;
    }

    public void setxPosition(Integer xPosition) {
        this.xPosition = xPosition;
    }

    public Integer getyPosition() {
        return yPosition;
    }

    public void setyPosition(Integer yPosition) {
        this.yPosition = yPosition;
    }

    public Integer getWidthPercendage() {
        return widthPercentage;
    }

    public void setWidthPercentage(Integer widthPercentage) {
        this.widthPercentage = widthPercentage;
    }

    public Integer getHeightPercentage() {
        return heightPercentage;
    }

    public void setHeightPercentage(Integer heightPercentage) {
        this.heightPercentage = heightPercentage;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
