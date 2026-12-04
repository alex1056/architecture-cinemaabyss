package api.events.dto;

public record EventResponse(String status) {
    public static EventResponse success() {
        return new EventResponse("success");
    }
}

