package dto.slide;

import java.util.List;

public class SlideDto {

    private Integer id;
    private String name;
    private Integer duration;
    private String backgroundColor;
    private List<SlideTextsDto> slideTexts;
    private List<SlideImageDto> slideImages;
    private List<SlideVideosDto> slideVideos;
    private Object jiraWidget;
    private boolean isTemplate = false;

    public Object getJiraWidget() {
        return jiraWidget;
    }

    public void setJiraWidget(Object jiraWidget) {
        this.jiraWidget = jiraWidget;
    }

    public Boolean getIsTemplate() {
        return isTemplate;
    }

    public void setIsTemplate(Boolean isTemplate) {
        this.isTemplate = isTemplate;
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

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public String getBackgroundColor() {
        return backgroundColor;
    }

    public void setBackgroundColor(String backgroundColor) {
        this.backgroundColor = backgroundColor;
    }

    public List<SlideTextsDto> getSlideTexts() {
        return slideTexts;
    }

    public void setSlideTexts(List<SlideTextsDto> slideTexts) {
        this.slideTexts = slideTexts;
    }

    public List<SlideImageDto> getSlideImages() {
        return slideImages;
    }

    public void setSlideImages(List<SlideImageDto> slideImages) {
        this.slideImages = slideImages;
    }

    public List<SlideVideosDto> getSlideVideos() {
        return slideVideos;
    }

    public void setSlideVideos(List<SlideVideosDto> slideVideos) {
        this.slideVideos = slideVideos;
    }
}