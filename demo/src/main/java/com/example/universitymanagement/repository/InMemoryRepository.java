package com.example.universitymanagement.repository;

import java.util.ArrayList;
import java.util.List;

import com.example.universitymanagement.model.BaseEntity;


public abstract class InMemoryRepository<T extends BaseEntity> extends AbstractRepo<T> {

    private final List<T> list = new ArrayList<>();
    private final String prefix;

    protected InMemoryRepository(String file, Class<T> type) {
        this.prefix = type.getSimpleName().toLowerCase();
        list.addAll(SeedReader.read(file, type));
    }

    public T save(T entity) {
        if (entity.getId() == null || entity.getId().isBlank()) {
            entity.setId(nextId(prefix));
        }

        // replace if it already exists (acts as update)
        delete(entity.getId());         
        list.add(entity);
        return entity;
    }

    public List<T> findAll() {
        //copy so it cant be modified
        return new ArrayList<>(list);   
    }
    
    public T findById(String id) {
        for(T ent : list){
            if(ent.getId().equals(id)){
                return ent;
            }
        }
        return null;
    }

    public boolean delete(String id) {
        int index = -1;

        for(T ent: list){
            index += 1;

            if(ent.getId().equals(id)){
                list.remove(index);
                return true;
            }
        }

        return false;
    }
}
