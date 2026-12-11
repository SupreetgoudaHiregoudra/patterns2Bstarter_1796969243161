
package com.upgrad.patterns.Config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestTemplate;

public class RestServiceGenerator {

    private static final Logger logger =
            LoggerFactory.getLogger(RestServiceGenerator.class);

    private static volatile RestTemplate restTemplate;

    private RestServiceGenerator() {
        // Prevent object creation from outside this class
    }

    public static RestTemplate GetInstance() {

        if (restTemplate == null) {

            synchronized (RestServiceGenerator.class) {

                if (restTemplate == null) {

                    restTemplate = new RestTemplateBuilder()
                            .interceptors((request, body, execution) -> {

                                logger.info(
                                        "Calling {} {}",
                                        request.getMethod(),
                                        request.getURI()
                                );

                                ClientHttpResponse response =
                                        execution.execute(request, body);

                                logger.info(
                                        "Call completed {} {} responded with {}",
                                        request.getMethod(),
                                        request.getURI(),
                                        response.getStatusCode()
                                );

                                return response;
                            })
                            .build();
                }
            }
        }

        return restTemplate;
    }
}
