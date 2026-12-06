package com.example.universitymanagement.repository;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

import org.springframework.core.io.ClassPathResource;

import tools.jackson.databind.JavaType;
import tools.jackson.databind.json.JsonMapper;

// reads the seed json shipped in resources/data, shared by the mysql and memory profiles
public final class SeedReader {

    private static final JsonMapper mapper = JsonMapper.builder().build();

    private SeedReader() {}

    public static <T> List<T> read(String file, Class<T> type) {
        JavaType listType = mapper.getTypeFactory().constructCollectionType(List.class, type);
        try (InputStream in = new ClassPathResource("data/" + file).getInputStream()) {
            return mapper.readValue(in, listType);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read seed file " + file, e);
        }
    }
}
