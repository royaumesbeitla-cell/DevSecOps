package com.example.inventory;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// Adds security headers to every response.
// Without them, OWASP ZAP reports warnings (clickjacking, XSS, MIME sniffing...).
@Component
public class SecurityHeadersFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain chain) throws ServletException, IOException {
        // Only load scripts, styles and data from our own server (blocks injected scripts)
        response.setHeader("Content-Security-Policy",
                "default-src 'self'; form-action 'self'; frame-ancestors 'none'; base-uri 'self'");
        // Do not let another website show our page inside a frame (clickjacking)
        response.setHeader("X-Frame-Options", "DENY");
        // The browser must trust the Content-Type we send
        response.setHeader("X-Content-Type-Options", "nosniff");
        // Do not leak our URLs to other websites
        response.setHeader("Referrer-Policy", "no-referrer");
        // The page never needs the camera, microphone or location
        response.setHeader("Permissions-Policy", "camera=(), microphone=(), geolocation=()");
        // Isolate our page from other websites' windows and resources
        response.setHeader("Cross-Origin-Opener-Policy", "same-origin");
        response.setHeader("Cross-Origin-Embedder-Policy", "require-corp");
        response.setHeader("Cross-Origin-Resource-Policy", "same-origin");
        // Do not keep responses in the browser cache
        response.setHeader("Cache-Control", "no-store");
        chain.doFilter(request, response);
    }
}
