package com.csemomin.fixedassets;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
}
