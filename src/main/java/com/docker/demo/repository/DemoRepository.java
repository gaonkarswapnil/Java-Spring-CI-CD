package com.docker.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.docker.demo.model.DemoDocument;

public interface DemoRepository extends MongoRepository<DemoDocument, String> {
}
