package com.example.universitymanagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.universitymanagement.model.BaseEntity;

// adapts a spring data JpaRepository to our Repo interface, so the services stay the same in the mysql profile
public abstract class JpaRepo<T extends BaseEntity> extends AbstractRepo<T> {

    private final JpaRepository<T, String> jpa;
    private final String prefix;

    protected JpaRepo(JpaRepository<T, String> jpa, Class<T> type) {
        this.jpa = jpa;
        this.prefix = type.getSimpleName().toLowerCase();
    }

    public T save(T entity) {
        if (entity.getId() == null || entity.getId().isBlank()) {
            entity.setId(nextId(prefix));
        }
        return jpa.save(entity);
    }

    public List<T> findAll() {
        return jpa.findAll();
    }

    // spring data throws on a null id, our Repo contract returns null/false like the file and memory repos
    public T findById(String id) {
        if (id == null) {
            return null;
        }
        return jpa.findById(id).orElse(null);
    }

    public boolean delete(String id) {
        if (id == null || !jpa.existsById(id)) {
            return false;
        }
        jpa.deleteById(id);
        return true;
    }
}
