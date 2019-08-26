package com.praadis.generic;

import java.util.List;

/**
 * @author shameem
 *
 * @param <T>
 */

public interface GenericService<T extends Object> {

	T save(T entity);
    
    T update(T entity);
  
    void delete(T entity);
  
    void delete(Integer id);
    
    void deleteInBatch(List<T> entities);
  
    T find(Integer id);
  
    List<T> findAll();
	
}
