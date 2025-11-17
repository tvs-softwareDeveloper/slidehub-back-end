package coupling;

import com.fasterxml.jackson.annotation.JsonBackReference;
import domain.Slide;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@Table(name = "slideTexts")
public class SlideTexts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false, name="id")
    private Integer id;

    @Column(nullable = false, name="text")
    private String text;

    @Column(nullable = false, name="xPosition")
    private Integer xPosition;

    @Column(nullable = false, name="yPosition")
    private Integer yPosition;

    @Column(nullable = false, name="textColor")
    private String textColor;

    @Column(nullable = false, name="width")
    private Integer width;

    @Column(nullable = false, name="height")
    private Integer height;

    @Column(nullable = false, name="fontSize")
    private String fontSize;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "slide_id", nullable = true)
    @JsonBackReference
    private Slide parentSlide;

    @Column(name="layer")
    private Integer layer;

    public SlideTexts(String text, Integer xPosition, Integer yPosition, String textColor, Integer width, Integer height, String fontSize, Slide parentSlide, Integer layer) {
        this.text = text;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.textColor = textColor;
        this.width = width;
        this.height = height;
        this.fontSize = fontSize;
        this.parentSlide = parentSlide;
        this.layer = layer;
    }

    public SlideTexts() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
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

    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public Integer getWidth() {
        return width;
    }

    public void setWidth(Integer width) {
        this.width = width;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public String getFontSize() {
        return fontSize;
    }

    public void setFontSize(String fontSize) {
        this.fontSize = fontSize;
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
        SlideTexts that = (SlideTexts) o;
        return Objects.equals(id, that.id) && Objects.equals(text, that.text) && Objects.equals(xPosition, that.xPosition) && Objects.equals(yPosition, that.yPosition) && Objects.equals(textColor, that.textColor) && Objects.equals(width, that.width) && Objects.equals(height, that.height) && Objects.equals(fontSize, that.fontSize) && Objects.equals(parentSlide, that.parentSlide) && Objects.equals(layer, that.layer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, text, xPosition, yPosition, textColor, width, height, fontSize, parentSlide, layer);
    }

    @Override
    public String toString() {
        return "SlideTexts{" +
                "id=" + id +
                ", text='" + text + '\'' +
                ", xPosition=" + xPosition +
                ", yPosition=" + yPosition +
                ", textColor='" + textColor + '\'' +
                ", width=" + width +
                ", height=" + height +
                ", fontSize='" + fontSize + '\'' +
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