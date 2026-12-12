
package com.upgrad.patterns.Filters;

import com.upgrad.patterns.Authentication.Authenticator;
import com.upgrad.patterns.Middleware.AuthenticationProcessor;

import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Configuration;
import org.springframework.util.StopWatch;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Slf4j
@Configuration
public class AuthFilter implements Filter {

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    ) throws IOException, ServletException {

        HttpServletRequest httpRequest =
                (HttpServletRequest) request;

        HttpServletResponse httpResponse =
                (HttpServletResponse) response;

        log.info(
                "Incoming request for {} {}",
                httpRequest.getMethod(),
                httpRequest.getRequestURI()
        );

        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        try {
            AuthenticationProcessor processor =
                    Authenticator.GetAuthProcessor();

            boolean authorized = processor.isAuthorized(
                    Authenticator.GetAuthProvider(httpRequest)
            );

            if (authorized) {
                chain.doFilter(request, response);
            } else {
                log.error("Authentication failed for {}",
                        httpRequest.getRequestURI());

                httpResponse.sendError(
                        HttpServletResponse.SC_UNAUTHORIZED,
                        "Invalid or missing authentication credentials"
                );
            }

        } finally {
            stopWatch.stop();

            log.info(
                    "{} {} completed in {} seconds",
                    httpRequest.getMethod(),
                    httpRequest.getRequestURI(),
                    stopWatch.getTotalTimeSeconds()
            );
        }
    }
}
