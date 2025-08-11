package com.example.CourseSearchAPI.Repository;

import com.example.CourseSearchAPI.model.Course;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends ElasticsearchRepository<Course, String> {
}

