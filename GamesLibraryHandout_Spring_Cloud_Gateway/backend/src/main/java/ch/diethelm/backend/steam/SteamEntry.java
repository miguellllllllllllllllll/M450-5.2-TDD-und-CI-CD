package ch.diethelm.backend.steam;

import com.fasterxml.jackson.annotation.JsonProperty;
public record SteamEntry(boolean success, Data data) {
    public record Data(String name,
                       @JsonProperty("short_description") String shortDescription,
                       @JsonProperty("header_image") String headerImage,
                       @JsonProperty("release_date") ReleaseDate releaseDate) { }
    public record ReleaseDate(String date) { }
}
