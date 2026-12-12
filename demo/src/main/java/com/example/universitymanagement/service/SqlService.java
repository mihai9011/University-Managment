package com.example.universitymanagement.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("mysql")
public class SqlService {

    public record SqlResult(List<String> columns, List<List<String>> rows, Integer updateCount) {}

    private final DataSource dataSource;

    public SqlService(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public SqlResult execute(String query) throws SQLException {
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException("Please enter an SQL query.");
        }

        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            boolean hasResultSet = statement.execute(query.trim());
            if (!hasResultSet) {
                return new SqlResult(List.of(), List.of(), statement.getUpdateCount());
            }

            try (ResultSet rs = statement.getResultSet()) {
                ResultSetMetaData meta = rs.getMetaData();
                int columnCount = meta.getColumnCount();
                List<String> columns = new ArrayList<>(columnCount);
                for (int i = 1; i <= columnCount; i++) {
                    columns.add(meta.getColumnLabel(i));
                }

                List<List<String>> rows = new ArrayList<>();
                while (rs.next()) {
                    List<String> row = new ArrayList<>(columnCount);
                    for (int i = 1; i <= columnCount; i++) {
                        Object value = rs.getObject(i);
                        row.add(value == null ? "NULL" : value.toString());
                    }
                    rows.add(row);
                }

                return new SqlResult(columns, rows, null);
            }
        }
    }
}
