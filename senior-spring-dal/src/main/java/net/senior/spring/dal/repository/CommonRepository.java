package net.senior.spring.dal.repository;

import java.util.List;

public interface CommonRepository<E> {

    E add(E entity);

    E update(E entity);

    void delete(Integer id);

    E findById(Integer id);

    List<E> findAll();
}
