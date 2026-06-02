package com.logistics.apigateway.filter;

import com.logistics.apigateway.security.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter {

	private final JwtUtil jwtUtil;

	public JwtAuthenticationFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

		String path = exchange.getRequest().getURI().getPath();

		// Skip auth endpoints
		if (path.startsWith("/auth/login")) {
			return chain.filter(exchange);
		}

		String header = exchange.getRequest().getHeaders().getFirst("Authorization");

		if (header == null || !header.startsWith("Bearer ")) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}

		String token = header.substring(7);

		try {
			Claims claims = jwtUtil.validateAndExtract(token);

			Long userId = claims.get("userId", Long.class);
			String username = claims.getSubject();
			String role = claims.get("role", String.class);

			System.out.println("*****Incoming Path: " + path);
			System.out.println("*****Authorization Header: " + header);
			System.out.println("*****Token: " + token);

			/*
			 * ServerHttpRequest modifiedRequest = exchange.getRequest().mutate()
			 * .header("X-User", username) .header("X-Role", role) .header("X-Branch",
			 * String.valueOf(claims.get("branchId", Long.class))) .header("X-Region",
			 * String.valueOf(claims.get("regionalId", Long.class))) .build();
			 */

			ServerHttpRequest modifiedRequest = exchange.getRequest().mutate()
					.header("X-UserId", String.valueOf(userId)).header("X-User", username).header("X-Role", role)
					.header("X-Branch", String.valueOf(claims.get("branchId", Long.class)))
					.header("X-Region", String.valueOf(claims.get("regionalId", Long.class))).build();

			return chain.filter(exchange.mutate().request(modifiedRequest).build());

		} catch (Exception ex) {
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
	}
}