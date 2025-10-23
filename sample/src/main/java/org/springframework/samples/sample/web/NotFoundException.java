package org.springframework.samples.sample.web;

public class NotFoundException extends RuntimeException {
	public NotFoundException(String type, Object id) {
		super(type + " with id=" + id + " not found");
	}
}

