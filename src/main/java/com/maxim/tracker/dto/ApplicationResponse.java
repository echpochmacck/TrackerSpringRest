package com.maxim.tracker.dto;

import java.time.LocalDate;

public record ApplicationResponse (
        int id,
        String name,
        String position,
        int payment,
        String status,
        LocalDate createdAt
){}