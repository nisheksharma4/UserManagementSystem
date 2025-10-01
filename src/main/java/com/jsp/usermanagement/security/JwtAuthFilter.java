package com.jsp.usermanagement.security;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter{
	
	private final JwtUtil jwtutil;
	private final UserDetailsService userDetailsService;
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String header = request.getHeader("Authorization");
		String token = null;
		
		if(StringUtils.hasText(header) && header.startsWith("Bearer ")) {
			token = header.substring(7);
		}
		
		if(token != null &&  jwtutil.isValid(token) && SecurityContextHolder.getContext().getAuthentication() == null) {
			String email = jwtutil.getSubject(token);
			
			//Extract roles from JWT
			
			List<String> roles = jwtutil.getRoles(token);
			List<GrantedAuthority> authorities = roles.stream()
					.map(r -> new SimpleGrantedAuthority("ROLE_" + r)) // Spring requires ROLE_ prefix
					.collect(Collectors.toList());
			
			UserDetails userDetails = userDetailsService.loadUserByUsername(email);
			
			UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetails, null, authorities);
			
			auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
			SecurityContextHolder.getContext().setAuthentication(auth);
		}
		
		filterChain.doFilter(request, response);
		
	}
	
	

}
