package com.csemomin.fixedassets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
class SpringErpFixedAssetsApplicationTests {

	@Autowired
	MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void aMonthPostsOnceAndTheJournalBalances() throws Exception {
		MvcResult created = mockMvc.perform(post("/api/v1/depreciation-runs")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"year\":2026,\"month\":12}"))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.totalMinor").value(854168))
				.andExpect(jsonPath("$.journal[0].debitMinor").value(854168))
				.andExpect(jsonPath("$.journal[1].creditMinor").value(854168))
				.andReturn();

		String id = com.jayway.jsonpath.JsonPath.read(created.getResponse().getContentAsString(), "$.id");

		mockMvc.perform(get("/api/v1/depreciation-runs/" + id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.lines.length()").value(2));

		mockMvc.perform(post("/api/v1/depreciation-runs")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"year\":2026,\"month\":12}"))
				.andExpect(status().isConflict());
	}

	@Test
	void parallelRunsForOneMonthPostOnceAndTheRestConflict() throws Exception {
		Callable<Integer> request = () -> mockMvc.perform(post("/api/v1/depreciation-runs")
						.contentType(MediaType.APPLICATION_JSON)
						.content("{\"year\":2027,\"month\":1}"))
				.andReturn().getResponse().getStatus();

		List<Integer> statuses = new ArrayList<>();
		try (ExecutorService pool = Executors.newFixedThreadPool(8)) {
			for (Future<Integer> answer : pool.invokeAll(Collections.nCopies(8, request))) {
				statuses.add(answer.get());
			}
		}
		Collections.sort(statuses);

		assertEquals(List.of(201, 409, 409, 409, 409, 409, 409, 409), statuses);
	}
}
