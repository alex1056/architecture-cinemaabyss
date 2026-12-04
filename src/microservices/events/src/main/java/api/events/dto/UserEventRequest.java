package api.events.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;

public record UserEventRequest(
        @JsonProperty("user_id") Long userId,
        String username,
        String action,
        Instant timestamp
) {}
