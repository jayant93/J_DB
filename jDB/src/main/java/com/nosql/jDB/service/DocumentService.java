package com.nosql.jDB.service;

import com.nosql.jDB.database.JDatabase;
import com.nosql.jDB.exceptions.DocumentNotFoundException;
import com.nosql.jDB.model.Collection;
import com.nosql.jDB.model.Document;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DocumentService {

    private final JDatabase database;

    public DocumentService(JDatabase database) {
        this.database = database;
    }

    public Document insert(String collectionName, Map<String, Object> fields) {
        Collection collection = database.getCollection(collectionName);
        Document doc = Document.create(fields);
        collection.addDocument(doc);
        return doc;
    }

    public Document findById(String collectionName, String id) {
        Collection collection = database.getCollection(collectionName);
        Document doc = collection.getDocument(id);
        if (doc == null) {
            throw new DocumentNotFoundException(
                    "Document '" + id + "' not found in collection '" + collectionName + "'");
        }
        return doc;
    }

    public List<Document> findAll(String collectionName) {
        return database.getCollection(collectionName).getAllDocuments();
    }

    public List<Document> findByField(String collectionName, String field, String value) {
        return database.getCollection(collectionName).getAllDocuments().stream()
                .filter(doc -> {
                    Object fieldValue = doc.getFields().get(field);
                    return fieldValue != null && fieldValue.toString().equals(value);
                })
                .collect(Collectors.toList());
    }

    public Document update(String collectionName, String id, Map<String, Object> newFields) {
        Collection collection = database.getCollection(collectionName);
        Document existing = collection.getDocument(id);
        if (existing == null) {
            throw new DocumentNotFoundException(
                    "Document '" + id + "' not found in collection '" + collectionName + "'");
        }
        existing.setFields(newFields);
        existing.setUpdatedAt(Instant.now());
        return existing;
    }

    public void delete(String collectionName, String id) {
        Collection collection = database.getCollection(collectionName);
        if (!collection.removeDocument(id)) {
            throw new DocumentNotFoundException(
                    "Document '" + id + "' not found in collection '" + collectionName + "'");
        }
    }
}
