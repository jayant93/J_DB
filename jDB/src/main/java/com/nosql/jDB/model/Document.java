package com.nosql.jDB.model;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Data
@Builder
public class Document {

    private String id;
    private Map<String, Object> fields;
    private Instant createdAt;
    private Instant updatedAt;

    public static Document create(Map<String, Object> fields) {
        Instant now = Instant.now();
        return Document.builder()
                .id(UUID.randomUUID().toString())
                .fields(fields)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }
}
