package com.practice.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.practice.entity.Courses;

import jakarta.persistence.criteria.Predicate;

public class CourseSpecification {
    public static Specification<Courses> search(String name, String description) {
	return (root, query, cb) -> {
	    List<Predicate> predicates = new ArrayList<>();

	    predicates.add(cb.isTrue(root.get("isActive")));

	    if (name != null && !name.isBlank()) {
		predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
	    }

	    if (description != null && !description.isBlank()) {
		predicates.add(cb.like(cb.lower(root.get("description")), "%" + description + "%"));
	    }

	    return cb.and(predicates.toArray(new Predicate[0]));
	};
    }
}
