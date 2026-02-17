package com.crypto.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.LocaleResolver;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LocaleUrlFilter extends OncePerRequestFilter {

    private final LocaleResolver localeResolver;
    private static final List<String> SUPPORTED_LOCALES = Arrays.asList("vi", "en");
    private static final Pattern LOCALE_PATTERN = Pattern
            .compile("^/(" + String.join("|", SUPPORTED_LOCALES) + ")(/.*)?$");

    public LocaleUrlFilter(LocaleResolver localeResolver) {
        this.localeResolver = localeResolver;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String requestURI = request.getRequestURI();

        // 1. Handle root redirect
        if (requestURI.equals("/") || requestURI.equals("")) {
            response.sendRedirect("/vi/");
            return;
        }

        // 2. Handle /vi or /en without trailing slash
        if (requestURI.equals("/vi") || requestURI.equals("/en")) {
            response.sendRedirect(requestURI + "/");
            return;
        }

        Matcher matcher = LOCALE_PATTERN.matcher(requestURI);
        if (matcher.find()) {
            String lang = matcher.group(1);
            String path = matcher.group(2);

            if (path == null || path.equals("")) {
                path = "/";
            }

            Locale locale = new Locale(lang);
            localeResolver.setLocale(request, response, locale);
            LocaleContextHolder.setLocale(locale);

            // 3. Localized path mapping (Smart translation)
            // Example: /vi/bai-viet -> /news
            String internalPath = path;

            // Define reserved paths that should NOT be treated as articles
            List<String> reservedPaths = Arrays.asList(
                    "/login", "/dang-nhap",
                    "/register", "/dang-ky",
                    "/market", "/thi-truong", "/news",
                    "/dashboard", "/static", "/assets", "/favicon.ico");

            if (lang.equals("vi")) {
                if (path.startsWith("/thi-truong")) {
                    internalPath = "/market" + path.substring(11);
                } else if (path.startsWith("/dang-nhap")) {
                    internalPath = "/login";
                } else if (path.startsWith("/dang-ky")) {
                    internalPath = "/register";
                } else {
                    // Check if it's a reserved path or root
                    boolean isReserved = reservedPaths.stream().anyMatch(path::startsWith);
                    if (!isReserved && !path.equals("/") && path.length() > 1) {
                        // Assume it's an article slug: /vi/slug -> /news/slug
                        internalPath = "/news" + path;
                    }
                }
            } else {
                // English logic
                if (!path.startsWith("/market") && !path.startsWith("/login") && !path.startsWith("/register")
                        && !path.equals("/") && path.length() > 1) {
                    // Check if it's likely an article (not reserved)
                    boolean isReserved = reservedPaths.stream().anyMatch(path::startsWith);
                    if (!isReserved) {
                        internalPath = "/news" + path;
                    }
                }
            }

            final String finalInternalPath = internalPath;
            System.out.println("LocaleUrlFilter: Forwarding " + requestURI + " to " + finalInternalPath);
            HttpServletRequestWrapper wrappedRequest = new HttpServletRequestWrapper(request) {
                @Override
                public String getRequestURI() {
                    return finalInternalPath;
                }

                @Override
                public String getServletPath() {
                    return finalInternalPath;
                }
            };

            request.getRequestDispatcher(finalInternalPath).forward(wrappedRequest, response);
            return;
        }

        filterChain.doFilter(request, response);
    }
}
