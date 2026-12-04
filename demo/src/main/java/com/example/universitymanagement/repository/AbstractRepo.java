package com.example.universitymanagement.repository;

import com.example.universitymanagement.model.BaseEntity;

public abstract class AbstractRepo<T extends BaseEntity> implements Repo<T> {

    // next readable id, e.g. "department-11"
    protected String nextId(String prefix) {
        int max = 0;
        for (T entity : findAll()) {
            String id = entity.getId();
            if (id != null && id.startsWith(prefix + "-")) {
                max = Math.max(max, Integer.parseInt(id.substring(prefix.length() + 1)));
            }
        }
        return prefix + "-" + (max + 1);
    }
}
