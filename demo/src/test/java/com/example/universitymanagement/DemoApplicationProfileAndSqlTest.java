package com.example.universitymanagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Scanner;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import com.example.universitymanagement.controller.SqlController;
import com.example.universitymanagement.service.SqlService;
import com.example.universitymanagement.service.SqlService.SqlResult;

class DemoApplicationProfileAndSqlTest {

    @Test
    void readProfileRepeatsUntilValidOptionIsEntered() {
        Scanner scanner = new Scanner("invalid\nsql\n  MYSQL \n");
        assertEquals("mysql", DemoApplication.readProfile(scanner));
    }

    @Test
    void readProfileDefaultsToFileOnEmptyOrClosedInput() {
        assertEquals("file", DemoApplication.readProfile(new Scanner("\n")));
        assertEquals("file", DemoApplication.readProfile(new Scanner("")));
        assertEquals("memory", DemoApplication.readProfile(new Scanner("Memory\n")));
    }

    @Test
    void sqlServiceExecutesSelectAndUpdateAndRejectsBlankQuery() throws Exception {
        DataSource ds = mock(DataSource.class);
        Connection conn = mock(Connection.class);
        Statement stmt = mock(Statement.class);
        ResultSet rs = mock(ResultSet.class);
        ResultSetMetaData meta = mock(ResultSetMetaData.class);

        when(ds.getConnection()).thenReturn(conn);
        when(conn.createStatement()).thenReturn(stmt);
        when(stmt.execute("SELECT id, name FROM student")).thenReturn(true);
        when(stmt.getResultSet()).thenReturn(rs);
        when(rs.getMetaData()).thenReturn(meta);
        when(meta.getColumnCount()).thenReturn(2);
        when(meta.getColumnLabel(1)).thenReturn("id");
        when(meta.getColumnLabel(2)).thenReturn("name");
        when(rs.next()).thenReturn(true, false);
        when(rs.getObject(1)).thenReturn("student-1");
        when(rs.getObject(2)).thenReturn("Andrei");

        SqlService service = new SqlService(ds);
        SqlResult selectResult = service.execute("SELECT id, name FROM student");
        assertEquals(List.of("id", "name"), selectResult.columns());
        assertEquals(List.of(List.of("student-1", "Andrei")), selectResult.rows());

        when(stmt.execute("DELETE FROM student WHERE id = 'student-1'")).thenReturn(false);
        when(stmt.getUpdateCount()).thenReturn(1);
        SqlResult updateResult = service.execute("DELETE FROM student WHERE id = 'student-1'");
        assertEquals(1, updateResult.updateCount());

        assertThrows(IllegalArgumentException.class, () -> service.execute("   "));
    }

    @Test
    void sqlControllerDisplaysSqlErrorWithoutThrowing() throws Exception {
        SqlService sqlService = mock(SqlService.class);
        when(sqlService.execute("SELECT * FROM missing")).thenThrow(new SQLException("Table 'missing' doesn't exist"));

        SqlController controller = new SqlController(sqlService);
        Model model = new ConcurrentModel();
        String view = controller.executeQuery("SELECT * FROM missing", model);

        assertEquals("sql/index", view);
        assertEquals("Table 'missing' doesn't exist", model.getAttribute("error"));
        assertEquals("SELECT * FROM missing", model.getAttribute("query"));
    }
}
