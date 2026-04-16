package com.contravel.utils;

import java.io.IOException;
import java.util.Collection;

import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;

import lombok.extern.log4j.Log4j;

@Log4j
@WebFilter(urlPatterns = "/")
public class SameSiteFilter implements javax.servlet.Filter {
	@Override
	public void init(FilterConfig filterConfig) throws ServletException {

	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		chain.doFilter(request, response);
		addSameSiteCookieAttribute((HttpServletResponse) response); // add SameSite=strict cookie attribute
	}

	private void addSameSiteCookieAttribute(HttpServletResponse response) {
		Collection<String> headers = response.getHeaders(HttpHeaders.SET_COOKIE);
		boolean firstHeader = true;
		for (String header : headers) { // there can be multiple Set-Cookie attributes
			if (firstHeader && header.contains("JSESSIONID")) {
				if (!header.contains("Secure")) {
					response.setHeader(HttpHeaders.SET_COOKIE, String.format("%s; %s", header, "SameSite=None;Secure"));
				} else {
					response.addHeader(HttpHeaders.SET_COOKIE, String.format("%s; %s", header, "SameSite=None"));
				}

				firstHeader = false;
				log.debug("Agregando SameSite " + header);
				continue;
			}
			// response.addHeader(HttpHeaders.SET_COOKIE, String.format("%s; %s", header,
			// "SameSite=None"));
		}
	}

	@Override
	public void destroy() {

	}
}