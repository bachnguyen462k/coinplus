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

            // 3. Localized path mapping (Simple translation)
            // Example: /vi/bai-viet -> /news
            String internalPath = path;
            if (lang.equals("vi")) {
                if (path.startsWith("/bai-viet")) {
                    internalPath = "/news" + path.substring(9);
                } else if (path.startsWith("/thi-truong")) {
                    internalPath = "/market" + path.substring(11);
                }
            }

            final String finalInternalPath = internalPath;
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
