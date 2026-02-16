package com.crypto.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.support.RequestContextUtils;

import java.util.Locale;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {

    private final MessageSource messageSource;

    @ModelAttribute
    public void addAttributes(HttpServletRequest request, Model model) {
        LocaleResolver localeResolver = RequestContextUtils.getLocaleResolver(request);
        if (localeResolver != null) {
            Locale locale = localeResolver.resolveLocale(request);
            String lang = locale.getLanguage();
            model.addAttribute("lang", lang);
            model.addAttribute("langPrefix", "/" + lang);

            String currentInternalPath = request.getRequestURI();
            model.addAttribute("currentPath", currentInternalPath);

            // Resolve localized paths for both languages
            String viPath = "/vi";
            String enPath = "/en";

            if (currentInternalPath.startsWith("/news")) {
                String subPath = currentInternalPath.substring(5);
                viPath += messageSource.getMessage("path.news", null, new Locale("vi")) + subPath;
                enPath += messageSource.getMessage("path.news", null, new Locale("en")) + subPath;
            } else if (currentInternalPath.startsWith("/market")) {
                String subPath = currentInternalPath.substring(7);
                viPath += messageSource.getMessage("path.market", null, new Locale("vi")) + subPath;
                enPath += messageSource.getMessage("path.market", null, new Locale("en")) + subPath;
            } else if (currentInternalPath.equals("/") || currentInternalPath.equals("")) {
                viPath += "/";
                enPath += "/";
            } else {
                viPath += currentInternalPath;
                enPath += currentInternalPath;
            }

            model.addAttribute("viPath", viPath);
            model.addAttribute("enPath", enPath);
        }
    }
}
