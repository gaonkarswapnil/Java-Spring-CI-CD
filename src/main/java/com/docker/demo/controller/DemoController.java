package com.docker.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docker.demo.model.DemoDocument;
import com.docker.demo.service.DemoService;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

	private final DemoService service;

	public DemoController(DemoService service) {
		this.service = service;
	}

	@GetMapping
	public List<DemoDocument> getAll() {
		return service.getAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<DemoDocument> getById(@PathVariable String id) {
		return service.getById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public ResponseEntity<DemoDocument> create(@RequestBody DemoDocument doc) {
		return ResponseEntity.status(HttpStatus.CREATED).body(service.create(doc));
	}
}
