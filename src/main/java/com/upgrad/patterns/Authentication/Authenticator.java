
package com.upgrad.patterns.Authentication;

import com.upgrad.patterns.Middleware.AuthenticationProcessor;
import com.upgrad.patterns.Middleware.BasicAuthProcessor;
import com.upgrad.patterns.Middleware.JwtAuthProcessor;

import javax.servlet.http.HttpServletRequest;

public class Authenticator {

    // Create and return the authentication processor chain
    public static AuthenticationProcessor GetAuthProcessor() {

        // Create the Basic authentication processor
        AuthenticationProcessor basicAuthProcessor =
                new BasicAuthProcessor(null);

        // Create the JWT processor and link it to Basic authentication
        AuthenticationProcessor jwtAuthProcessor =
                new JwtAuthProcessor(basicAuthProcessor);

        // Return JWT processor as the first processor in the chain
        return jwtAuthProcessor;
    }

    public static AuthenticationProvider GetAuthProvider(
            HttpServletRequest request) {

        if (request.getHeader("Authorization") != null) {
            return new JwtAuthProvider(
                    request.getHeader("Authorization")
            );
        }

        return new BasicAuthProvider(
                request.getHeader("Username"),
                request.getHeader("Password")
        );
    }
}
