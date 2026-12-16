package com.docker.demo.service;

import java.util.List;
import java.util.Optional;

import com.docker.demo.model.DemoDocument;

public interface DemoService {

	List<DemoDocument> getAll();

	Optional<DemoDocument> getById(String id);

	DemoDocument create(DemoDocument doc);
}
