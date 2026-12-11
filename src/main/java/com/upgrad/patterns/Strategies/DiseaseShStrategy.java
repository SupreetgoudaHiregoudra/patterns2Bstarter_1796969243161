
package com.upgrad.patterns.Strategies;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.upgrad.patterns.Config.RestServiceGenerator;
import com.upgrad.patterns.Entity.DiseaseShResponse;
import com.upgrad.patterns.Interfaces.IndianDiseaseStat;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.io.InputStream;

@Service
public class DiseaseShStrategy implements IndianDiseaseStat {

    private static final Logger logger =
            LoggerFactory.getLogger(DiseaseShStrategy.class);

    private RestTemplate restTemplate;

    @Value("${config.diseaseSh-io-url}")
    private String baseUrl;

    public DiseaseShStrategy() {
        restTemplate = RestServiceGenerator.GetInstance();
    }

    @Override
    public String GetActiveCount() {

        try {
            DiseaseShResponse response =
                    getDiseaseShResponseResponses();

            return String.valueOf(
                    Math.round(response.getCases())
            );

        } catch (Exception exception) {

            logger.error(
                    "Error while fetching DiseaseSh response",
                    exception
            );

            return null;
        }
    }

    private DiseaseShResponse getDiseaseShResponseResponses()
            throws IOException {

        ObjectMapper objectMapper = new ObjectMapper();

        ClassPathResource resource =
                new ClassPathResource("DiseaseSh.json");

        try (InputStream inputStream = resource.getInputStream()) {

            return objectMapper.readValue(
                    inputStream,
                    DiseaseShResponse.class
            );
        }
    }
}
