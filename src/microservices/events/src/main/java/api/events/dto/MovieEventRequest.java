package api.events.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MovieEventRequest(
        @JsonProperty("movie_id") Long movieId,
        String title,
        String action,
        @JsonProperty("user_id") Long userId
) {}
