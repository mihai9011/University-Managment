package com.example.universitymanagement.controller;

import java.sql.SQLException;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.universitymanagement.service.SqlService;
import com.example.universitymanagement.service.SqlService.SqlResult;

@Controller
@Profile("mysql")
@RequestMapping("/sql")
public class SqlController {

    private final SqlService sqlService;

    public SqlController(SqlService sqlService) {
        this.sqlService = sqlService;
    }

    @GetMapping
    public String showConsole(Model model) {
        model.addAttribute("query", "SHOW TABLES;");
        return "sql/index";
    }

    @PostMapping
    public String executeQuery(@RequestParam(name = "query", defaultValue = "") String query, Model model) {
        model.addAttribute("query", query);
        try {
            SqlResult result = sqlService.execute(query);
            model.addAttribute("columns", result.columns());
            model.addAttribute("rows", result.rows());
            model.addAttribute("updateCount", result.updateCount());
        } catch (IllegalArgumentException | SQLException e) {
            model.addAttribute("error", e.getMessage());
        }
        return "sql/index";
    }
}
