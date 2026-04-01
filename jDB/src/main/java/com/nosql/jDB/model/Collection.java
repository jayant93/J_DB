package com.nosql.jDB.model;

import lombok.Getter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Getter
public class Collection {

    private final String name;
    private final Instant createdAt;
    private final ConcurrentHashMap<String, Document> documents = new ConcurrentHashMap<>();

    public Collection(String name) {
        this.name = name;
        this.createdAt = Instant.now();
    }

    public void addDocument(Document doc) {
        documents.put(doc.getId(), doc);
    }

    public Document getDocument(String id) {
        return documents.get(id);
    }

    public boolean removeDocument(String id) {
        return documents.remove(id) != null;
    }

    public List<Document> getAllDocuments() {
        return new ArrayList<>(documents.values());
    }

    public int size() {
        return documents.size();
    }
}
