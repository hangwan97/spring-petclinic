package org.springframework.samples.sample.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.samples.sample.api.dto.SampleItemRequest;
import org.springframework.samples.sample.api.dto.SampleItemResponse;
import org.springframework.samples.sample.domain.SampleItem;
import org.springframework.samples.sample.domain.SampleItemRepository;
import org.springframework.samples.sample.web.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class SampleItemService {

	private final SampleItemRepository repository;

	public SampleItemService(SampleItemRepository repository) {
		this.repository = repository;
	}

	public List<SampleItemResponse> findAll() {
		return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
	}

	public SampleItemResponse findById(Long id) {
		SampleItem item = repository.findById(id).orElseThrow(() -> new NotFoundException("SampleItem", id));
		return toResponse(item);
	}

	public SampleItemResponse create(SampleItemRequest request) {
		SampleItem saved = repository.save(new SampleItem(request.getName(), request.getDescription()));
		return toResponse(saved);
	}

	public SampleItemResponse update(Long id, SampleItemRequest request) {
		SampleItem item = repository.findById(id).orElseThrow(() -> new NotFoundException("SampleItem", id));
		item.setName(request.getName());
		item.setDescription(request.getDescription());
		return toResponse(item);
	}

	public void delete(Long id) {
		if (!repository.existsById(id)) {
			throw new NotFoundException("SampleItem", id);
		}
		repository.deleteById(id);
	}

	private SampleItemResponse toResponse(SampleItem item) {
		return new SampleItemResponse(item.getId(), item.getName(), item.getDescription());
	}
}

