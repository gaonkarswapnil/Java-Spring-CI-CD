package com.docker.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.docker.demo.model.DemoDocument;
import com.docker.demo.repository.DemoRepository;

@Service
public class DemoServiceImpl implements DemoService {

	private final DemoRepository repository;

	public DemoServiceImpl(DemoRepository repository) {
		this.repository = repository;
	}

	@Override
	public List<DemoDocument> getAll() {
		return repository.findAll();
	}

	@Override
	public Optional<DemoDocument> getById(String id) {
		return repository.findById(id);
	}

	@Override
	public DemoDocument create(DemoDocument doc) {
		doc.setId(null); // let MongoDB generate the id
		return repository.save(doc);
	}
}
