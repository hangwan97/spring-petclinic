package org.springframework.samples.sample.web;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.samples.sample.api.dto.SampleItemRequest;
import org.springframework.samples.sample.api.dto.SampleItemResponse;
import org.springframework.samples.sample.service.SampleItemService;

@RestController
@RequestMapping("/api/sample-items")
public class SampleItemController {

	private final SampleItemService service;

	public SampleItemController(SampleItemService service) {
		this.service = service;
	}

	@GetMapping
	public List<SampleItemResponse> list() {
		return service.findAll();
	}

	@GetMapping("/{id}")
	public SampleItemResponse get(@PathVariable Long id) {
		return service.findById(id);
	}

	@PostMapping
	public ResponseEntity<SampleItemResponse> create(@Validated @RequestBody SampleItemRequest request) {
		SampleItemResponse created = service.create(request);
		return ResponseEntity.created(URI.create("/api/sample-items/" + created.getId())).body(created);
	}

	@PutMapping("/{id}")
	public SampleItemResponse update(@PathVariable Long id, @Validated @RequestBody SampleItemRequest request) {
		return service.update(id, request);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		service.delete(id);
		return ResponseEntity.noContent().build();
	}
}

