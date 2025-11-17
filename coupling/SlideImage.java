package coupling;

import com.fasterxml.jackson.annotation.JsonBackReference;
import domain.Slide;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "slideImage")
public class SlideImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name = "id")
    private Integer id;

    @Column(nullable = false, name = "name")
    private String name;

    @Column(nullable = false, name = "xPosition")
    private Integer xPosition;

    @Column(nullable = false, name = "yPosition")
    private Integer yPosition;

    @Column(nullable = false, name = "widthPercentage")
    private Integer widthPercentage;

    @Column(nullable = false, name = "heightPercentage")
    private Integer heightPercentage;

    @Column(nullable = false, name = "imageUrl")
    private String imageUrl;

    @Transient
    private String base64;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slide_id", nullable = true)
    @JsonBackReference
    private Slide parentSlide;

    public String getBase64() {
        return base64;
    }

    public void setBase64(String base64) {
        this.base64 = base64;
    }

    @Column(name="layer")
    private Integer layer;

    public SlideImage(String name, Integer xPosition, Integer yPosition, Integer widthPercentage, Integer heightPercentage, String imageUrl, Slide parentSlide, Integer layer) {
        this.name = name;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        setWidthPercentage(widthPercentage);
        setHeightPercentage(heightPercentage);
        this.imageUrl = imageUrl;
        this.parentSlide = parentSlide;
        this.layer = layer;
    }

    public SlideImage() {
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

    public Integer getWidthPercentage() {
        return widthPercentage;
    }

    /**
     * Sets the width of the image with an upper limit of 100%
     * @param widthPercentage width in percentages
     * @throws IllegalArgumentException whenever the bound exceeds 100%
     */
    public void setWidthPercentage(Integer widthPercentage) {
        this.widthPercentage = Math.min(widthPercentage, 100);
    }
    public void setHeightPercentage(Integer heightPercentage) {
        this.heightPercentage = Math.min(heightPercentage, 100);
    }


    public Integer getHeightPercentage() {
        return heightPercentage;
    }

//    /**
//     * Sets the height of the image with an upper limit of 100%
//     * @param heightPercentage height in percentages
//     * @throws IllegalArgumentException whenever the bound exceeds 100%
//     */
//    public void setHeightPercentage(Integer heightPercentage) {
//        if (heightPercentage <= 100)
//            this.heightPercentage = heightPercentage;
//        else
//            throw new IllegalArgumentException("Height is bigger then 100%");
//    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public Slide getParentSlide() {
        return parentSlide;
    }

    public void setParentSlide(Slide parentSlide) {
        this.parentSlide = parentSlide;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SlideImage that = (SlideImage) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(xPosition, that.xPosition) && Objects.equals(yPosition, that.yPosition) && Objects.equals(widthPercentage, that.widthPercentage) && Objects.equals(heightPercentage, that.heightPercentage) && Objects.equals(imageUrl, that.imageUrl) && Objects.equals(parentSlide, that.parentSlide)&& Objects.equals(layer, that.layer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, xPosition, yPosition, widthPercentage, heightPercentage, imageUrl, parentSlide, layer);
    }

    @Override
    public String toString() {
        return "SlideImages{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", xPosition=" + xPosition +
                ", yPosition=" + yPosition +
                ", width=" + widthPercentage +
                ", height=" + heightPercentage +
                ", imageUrl='" + imageUrl + '\'' +
                ", parentSlide=" + parentSlide +
                ", layer=" + layer +
                '}';
    }

    public Integer getLayer() {
        return layer;
    }

    public void setLayer(Integer layer) {
        this.layer = layer;
    }
}
