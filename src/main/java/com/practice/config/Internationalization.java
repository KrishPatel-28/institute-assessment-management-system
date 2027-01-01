package com.practice.config;

import java.util.List;
import java.util.Locale;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class Internationalization {

    private static final List<Locale> SUPPORTED_LOCALES = List.of(Locale.ENGLISH);

    /**
     * The bean must be named "localeResolver", otherwise DispatcherServlet ignores
     * it. Falls back to English for missing, malformed or unsupported
     * Accept-Language headers (Locale.lookup returns null for those).
     */
    @Bean
    LocaleResolver localeResolver() {
	AcceptHeaderLocaleResolver resolver = new AcceptHeaderLocaleResolver() {
	    @Override
	    public Locale resolveLocale(final HttpServletRequest request) {
		final String header = request.getHeader("Accept-Language");
		if (header == null || header.isBlank()) {
		    return Locale.ENGLISH;
		}
		try {
		    final Locale match = Locale.lookup(Locale.LanguageRange.parse(header), SUPPORTED_LOCALES);
		    return match != null ? match : Locale.ENGLISH;
		} catch (IllegalArgumentException ex) {
		    log.debug("Malformed Accept-Language header '{}', using English", header);
		    return Locale.ENGLISH;
		}
	    }
	};
	resolver.setDefaultLocale(Locale.ENGLISH);
	return resolver;
    }

    /**
     * Binds messages.properties to the application.
     */
    @Bean
    ReloadableResourceBundleMessageSource messageSource() {
	final ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
	messageSource.setBasename("classpath:messages");
	messageSource.setCacheSeconds(3600);
	messageSource.setDefaultEncoding("UTF-8");
	messageSource.setUseCodeAsDefaultMessage(true);
	return messageSource;
    }

    /**
     * Lets bean-validation messages such as {student.name.blank} resolve from
     * messages.properties.
     */
    @Bean
    LocalValidatorFactoryBean validator() {
	final LocalValidatorFactoryBean bean = new LocalValidatorFactoryBean();
	bean.setValidationMessageSource(messageSource());
	return bean;
    }
}
