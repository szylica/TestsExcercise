package org.szylica.persistance.db.repository;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T> {
    List<T> findAll();
    Optional<T> findOne(Long id);
    T save(T t);
}
