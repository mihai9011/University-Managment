package com.example.universitymanagement;

import java.util.Scanner;
import java.util.Set;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	private static final Set<String> VALID_PROFILES = Set.of("file", "memory", "mysql");

	public static void main(String[] args) {
		String profile;
		try (Scanner scanner = new Scanner(System.in)) {
			profile = readProfile(scanner);
		}

		SpringApplication app = new SpringApplication(DemoApplication.class);
		app.setAdditionalProfiles(profile);
		app.run(args);
	}

	static String readProfile(Scanner scanner) {
		while (true) {
			System.out.print("Storage (file/memory/mysql) [default: file]: ");
			if (!scanner.hasNextLine()) {
				return "file";
			}
			String input = scanner.nextLine().trim().toLowerCase();
			if (input.isEmpty()) {
				return "file";
			}
			if (VALID_PROFILES.contains(input)) {
				return input;
			}
			System.out.println("Invalid storage option '" + input + "'. Please enter file, memory, or mysql.");
		}
	}
}