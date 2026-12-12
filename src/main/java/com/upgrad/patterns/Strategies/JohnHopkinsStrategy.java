
package com.upgrad.patterns.Strategies;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.upgrad.patterns.Config.RestServiceGenerator;
import com.upgrad.patterns.Entity.JohnHopkinResponse;
import com.upgrad.patterns.Interfaces.IndianDiseaseStat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

@Service
public class JohnHopkinsStrategy implements IndianDiseaseStat {

	private Logger logger = LoggerFactory.getLogger(JohnHopkinsStrategy.class);

	private RestTemplate restTemplate;

	@Value("${config.john-hopkins-url}")
	private String baseUrl;

	public JohnHopkinsStrategy() {
		restTemplate = RestServiceGenerator.GetInstance();
	}

	@Override
	public String GetActiveCount() {

		try {
			// Get the response from the JSON file
			JohnHopkinResponse[] responses = getJohnHopkinResponses();

			// Filter records where country is India
			// Extract confirmed cases and calculate their sum
			Float totalConfirmed = Arrays.stream(responses)
					.filter(response -> "India".equals(response.getCountry()))
					.map(response -> response.getStats().getConfirmed())
					.reduce(0.0f, Float::sum);

			// Round the result to 0 decimal places
			return String.valueOf(Math.round(totalConfirmed));

		} catch (Exception e) {
			// Log the error
			logger.error("Error while fetching John Hopkins response", e);

			// Return null if an error occurs
			return null;
		}
	}

	private JohnHopkinResponse[] getJohnHopkinResponses() throws IOException {

		ObjectMapper objectMapper = new ObjectMapper();

		ClassPathResource resource = new ClassPathResource("JohnHopkins.json");

		try (InputStream inputStream = resource.getInputStream()) {

			JohnHopkinResponse response = objectMapper.readValue(
					inputStream,
					JohnHopkinResponse.class
			);

			return new JohnHopkinResponse[]{response};
		}
	}
}
