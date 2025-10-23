package org.springframework.samples.sample.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SampleItemControllerTests {

	@Autowired
	MockMvc mockMvc;

	@Autowired
	ObjectMapper objectMapper;

	@Test
	@DisplayName("List sample items returns seeded data")
	void listItems() throws Exception {
		mockMvc.perform(get("/api/sample-items"))
			.andDo(print())
			.andExpect(status().isOk())
			.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
			.andExpect(jsonPath("$[0].id").exists());
	}

	@Test
	@DisplayName("Create, fetch, update and delete sample item lifecycle")
	void lifecycle() throws Exception {
		// Create
		String createPayload = "{\"name\":\"Lifecycle Item\",\"description\":\"Created in test\"}";
		String createResponse = mockMvc.perform(post("/api/sample-items")
			.contentType(MediaType.APPLICATION_JSON)
			.content(createPayload))
			.andDo(print())
			.andExpect(status().isCreated())
			.andExpect(header().exists("Location"))
			.andReturn().getResponse().getContentAsString();

		JsonNode created = objectMapper.readTree(createResponse);
		Long id = created.get("id").asLong();
		assertThat(id).isNotNull();

		// Fetch
		mockMvc.perform(get("/api/sample-items/{id}", id))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("Lifecycle Item"));

		// Update
		String updatePayload = "{\"name\":\"Updated Item\",\"description\":\"Updated desc\"}";
		mockMvc.perform(put("/api/sample-items/{id}", id)
			.contentType(MediaType.APPLICATION_JSON)
			.content(updatePayload))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("Updated Item"));

		// Delete
		mockMvc.perform(delete("/api/sample-items/{id}", id))
			.andExpect(status().isNoContent());

		// Verify gone
		mockMvc.perform(get("/api/sample-items/{id}", id))
			.andExpect(status().isNotFound());
	}

	@Test
	@DisplayName("Validation error on missing name field")
	void validationError() throws Exception {
		String invalidPayload = "{\"name\":\"\"}";
		mockMvc.perform(post("/api/sample-items")
			.contentType(MediaType.APPLICATION_JSON)
			.content(invalidPayload))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.error").value("Validation Failed"));
	}

	@Test
	@DisplayName("Not found returns 404 JSON body")
	void notFound() throws Exception {
		mockMvc.perform(get("/api/sample-items/{id}", 999999))
			.andExpect(status().isNotFound())
			.andExpect(jsonPath("$.error").value("Not Found"));
	}
}

