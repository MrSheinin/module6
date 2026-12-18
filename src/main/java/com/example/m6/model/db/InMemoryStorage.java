package com.example.m6.model.db;

import java.util.Optional;


/**
 * A basic data storage interface;
 * while not all of its advantages are currently being utilized,
 * it could prove useful for extending the application and storing other entities.
 */
public interface InMemoryStorage<T> {
    T save(T entity);
    Optional<T> findById(Long id);
}
