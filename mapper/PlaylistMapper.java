package mapper;

import domain.Playlist;
import domain.Slide;
import dto.playlist.PlaylistDto;
import dto.slide.SlideDto;
import dto.slide.SlideTextsDto;
import dto.slide.SlideImageDto;
import dto.slide.SlideVideosDto;

import java.util.Set;
import java.util.stream.Collectors;

public class PlaylistMapper {

    public static PlaylistDto toDto(Playlist playlist, Set<Slide> slides) {
        if (playlist == null) return null;

        PlaylistDto dto = new PlaylistDto();
        dto.setId(playlist.getId());
        dto.setName(playlist.getName());
        dto.setDescription(playlist.getDescription());

        if (slides != null) {
            Set<SlideDto> slideDtos = slides.stream()
                    .map(PlaylistMapper::slideToDto)
                    .collect(Collectors.toSet());
            dto.setSlides(slideDtos);
        }

        return dto;
    }

    private static SlideDto slideToDto(Slide slide) {
        if (slide == null) return null;

        SlideDto dto = new SlideDto();
        dto.setId(slide.getId());
        dto.setName(slide.getName());
        dto.setDuration(slide.getDuration());
        dto.setBackgroundColor(slide.getBackgroundColor());
        dto.setIsTemplate(slide.getIsTemplate());

        if (slide.getSlideTexts() != null) {
            dto.setSlideTexts(
                    slide.getSlideTexts().stream()
                            .map(text -> {
                                SlideTextsDto textDto = new SlideTextsDto();
                                textDto.setId(text.getId());
                                textDto.setText(text.getText());
                                textDto.setxPosition(text.getxPosition());
                                textDto.setyPosition(text.getyPosition());
                                textDto.setTextColor(text.getTextColor());
                                textDto.setWidth(text.getWidth());
                                textDto.setHeight(text.getHeight());
                                textDto.setFontSize(text.getFontSize());
                                textDto.setLayer(text.getLayer());
                                return textDto;
                            })
                            .collect(Collectors.toList())
            );
        }

        if (slide.getSlideImages() != null) {
            dto.setSlideImages(
                    slide.getSlideImages().stream()
                            .map(img -> {
                                SlideImageDto imgDto = new SlideImageDto();
                                imgDto.setId(img.getId());
                                imgDto.setName(img.getName());
                                imgDto.setxPosition(img.getxPosition());
                                imgDto.setyPosition(img.getyPosition());
                                imgDto.setWidthPercentage(img.getWidthPercentage());
                                imgDto.setHeightPercentage(img.getHeightPercentage());
                                imgDto.setImageUrl(img.getImageUrl());
                                imgDto.setLayer(img.getLayer());
                                imgDto.setBase64(img.getBase64());
                                return imgDto;
                            })
                            .collect(Collectors.toList())
            );
        }

        if (slide.getSlideVideos() != null) {
            dto.setSlideVideos(
                    slide.getSlideVideos().stream()
                            .map(video -> {
                                SlideVideosDto videoDto = new SlideVideosDto();
                                videoDto.setId(video.getId());
                                videoDto.setName(video.getName());
                                videoDto.setVideoUrl(video.getVideoUrl());
                                videoDto.setLayer(video.getLayer());
                                return videoDto;
                            })
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }
}