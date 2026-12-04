package com.example.universitymanagement;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		String profile;
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("Storage (file/memory/mysql): ");
			profile = scanner.nextLine().trim();
		}

		SpringApplication app = new SpringApplication(DemoApplication.class);
		if (!profile.isEmpty()) {
			app.setAdditionalProfiles(profile);
		}
		app.run(args);
	}
}