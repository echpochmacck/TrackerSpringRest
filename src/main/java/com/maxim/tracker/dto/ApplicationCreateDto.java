package com.maxim.tracker.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ApplicationCreateDto(
        String company,
        String position,
        int payment,
        @JsonProperty("status_id") int statusId
) {
}
