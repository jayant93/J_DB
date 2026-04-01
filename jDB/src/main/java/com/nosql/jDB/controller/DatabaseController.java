package com.nosql.jDB.controller;

import com.nosql.jDB.model.Document;
import com.nosql.jDB.service.CollectionService;
import com.nosql.jDB.service.DocumentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/jdb")
public class DatabaseController {

    private final CollectionService collectionService;
    private final DocumentService documentService;

    public DatabaseController(CollectionService collectionService, DocumentService documentService) {
        this.collectionService = collectionService;
        this.documentService = documentService;
    }

    // ── Collections ────────────────────────────────────────────────────────────

    @PostMapping("/collections")
    public ResponseEntity<String> createCollection(@RequestParam String name) {
        collectionService.create(name);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Collection '" + name + "' created");
    }

    @GetMapping("/collections")
    public ResponseEntity<Set<String>> listCollections() {
        return ResponseEntity.ok(collectionService.listAll());
    }

    @DeleteMapping("/collections/{name}")
    public ResponseEntity<String> dropCollection(@PathVariable String name) {
        collectionService.drop(name);
        return ResponseEntity.ok("Collection '" + name + "' dropped");
    }

    // ── Documents ──────────────────────────────────────────────────────────────

    @PostMapping("/collections/{name}/documents")
    public ResponseEntity<Document> insertDocument(@PathVariable String name,
                                                   @RequestBody Map<String, Object> fields) {
        Document doc = documentService.insert(name, fields);
        return ResponseEntity.status(HttpStatus.CREATED).body(doc);
    }

    /**
     * GET /jdb/collections/{name}/documents
     * Optional query: ?field=fieldName&value=fieldValue  →  simple equality filter
     */
    @GetMapping("/collections/{name}/documents")
    public ResponseEntity<List<Document>> getDocuments(@PathVariable String name,
                                                       @RequestParam(required = false) String field,
                                                       @RequestParam(required = false) String value) {
        List<Document> docs = (field != null && value != null)
                ? documentService.findByField(name, field, value)
                : documentService.findAll(name);
        return ResponseEntity.ok(docs);
    }

    @GetMapping("/collections/{name}/documents/{id}")
    public ResponseEntity<Document> getDocumentById(@PathVariable String name,
                                                    @PathVariable String id) {
        return ResponseEntity.ok(documentService.findById(name, id));
    }

    @PutMapping("/collections/{name}/documents/{id}")
    public ResponseEntity<Document> updateDocument(@PathVariable String name,
                                                   @PathVariable String id,
                                                   @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(documentService.update(name, id, fields));
    }

    @DeleteMapping("/collections/{name}/documents/{id}")
    public ResponseEntity<String> deleteDocument(@PathVariable String name,
                                                 @PathVariable String id) {
        documentService.delete(name, id);
        return ResponseEntity.ok("Document '" + id + "' deleted from collection '" + name + "'");
    }
}
