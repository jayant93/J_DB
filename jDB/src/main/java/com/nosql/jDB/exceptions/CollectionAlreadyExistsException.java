package com.nosql.jDB.exceptions;

public class CollectionAlreadyExistsException extends RuntimeException {

    public CollectionAlreadyExistsException(String message) {
        super(message);
    }
}
