package com.nosql.jDB.service;

import com.nosql.jDB.database.JDatabase;
import com.nosql.jDB.model.Collection;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class CollectionService {

    private final JDatabase database;

    public CollectionService(JDatabase database) {
        this.database = database;
    }

    public Collection create(String name) {
        return database.createCollection(name);
    }

    public void drop(String name) {
        database.dropCollection(name);
    }

    public Set<String> listAll() {
        return database.listCollections();
    }

    public Collection get(String name) {
        return database.getCollection(name);
    }
}
