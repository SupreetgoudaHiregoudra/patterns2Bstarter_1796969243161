
package com.upgrad.patterns.Authentication;

import com.upgrad.patterns.Middleware.AuthenticationProcessor;
import com.upgrad.patterns.Middleware.BasicAuthProcessor;
import com.upgrad.patterns.Middleware.JwtAuthProcessor;

import javax.servlet.http.HttpServletRequest;

public class Authenticator {

    public static AuthenticationProcessor GetAuthProcessor() {

        AuthenticationProcessor basicAuthProcessor =
                new BasicAuthProcessor(null);

        AuthenticationProcessor jwtAuthProcessor =
                new JwtAuthProcessor(basicAuthProcessor);

        return jwtAuthProcessor;
    }

    public static AuthenticationProvider GetAuthProvider(
            HttpServletRequest request) {

        String authorization =
                request.getHeader("Authorization");

        if (authorization != null) {
            return new JwtAuthProvider(authorization);
        }

        return new BasicAuthProvider(
                request.getHeader("Username"),
                request.getHeader("Password")
        );
    }
}
