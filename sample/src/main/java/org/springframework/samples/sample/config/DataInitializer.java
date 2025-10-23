package org.springframework.samples.sample.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.samples.sample.domain.SampleItem;
import org.springframework.samples.sample.domain.SampleItemRepository;

@Configuration
public class DataInitializer {

	@Bean
	CommandLineRunner loadSampleData(SampleItemRepository repository) {
		return args -> {
			if (repository.count() == 0) {
				repository.save(new SampleItem("Getting Started", "An example item to explore the API"));
				repository.save(new SampleItem("Second Item", "Another sample entity"));
			}
		};
	}
}

