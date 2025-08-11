package com.example.CourseSearchAPI;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;

@SpringBootApplication
@EnableElasticsearchRepositories
public class CourseSearchApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(CourseSearchApiApplication.class, args);
	}
}

