package com.nosql.jDB.database;

import com.nosql.jDB.exceptions.CollectionAlreadyExistsException;
import com.nosql.jDB.exceptions.CollectionNotFoundException;
import com.nosql.jDB.model.Collection;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class JDatabase {

    private final ConcurrentHashMap<String, Collection> collections = new ConcurrentHashMap<>();

    public Collection createCollection(String name) {
        if (collections.containsKey(name)) {
            throw new CollectionAlreadyExistsException("Collection '" + name + "' already exists");
        }
        Collection col = new Collection(name);
        collections.put(name, col);
        return col;
    }

    public Collection getCollection(String name) {
        Collection col = collections.get(name);
        if (col == null) {
            throw new CollectionNotFoundException("Collection '" + name + "' not found");
        }
        return col;
    }

    public void dropCollection(String name) {
        if (collections.remove(name) == null) {
            throw new CollectionNotFoundException("Collection '" + name + "' not found");
        }
    }

    public Set<String> listCollections() {
        return collections.keySet();
    }
}
