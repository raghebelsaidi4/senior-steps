package net.senior.dal.repository;

import java.util.List;

public interface CommonRepository<E> {
    public E add(E entity);

    public E update(E entity);

    public void delete(Integer id);

    public E findById(Integer id);

    public List<E> findAll();
}
