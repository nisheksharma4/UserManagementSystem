package com.jsp.usermanagement.controller;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.usermanagement.dto.LoginRequest;
import com.jsp.usermanagement.dto.LoginResponse;
import com.jsp.usermanagement.dto.RegisterRequest;
import com.jsp.usermanagement.dto.UserDto;
import com.jsp.usermanagement.entity.Role;
import com.jsp.usermanagement.entity.User;
import com.jsp.usermanagement.security.JwtUtil;
import com.jsp.usermanagement.security.SecurityUser;
import com.jsp.usermanagement.service.UserService;
import com.jsp.usermanagement.utility.MapperClass;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthenticationManager authManger;
	private final JwtUtil jwtUtil;
	private final UserService userService;
	private final MapperClass mapperClass;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest req){
		Authentication auth = authManger
				.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
		SecurityContextHolder.getContext().setAuthentication(auth);
		
		SecurityUser su = (SecurityUser) auth.getPrincipal();
		var roles = su.getAuthorities().stream().map(a -> a.getAuthority().replace("ROLE_", "")).collect(Collectors.toSet());
		
		String token = jwtUtil.generateToken(su.getUsername(), roles);
		long exp = System.currentTimeMillis() + 0; //client uses exp from token if needed
		return ResponseEntity.ok(new LoginResponse(token, exp));
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> register(@Valid @RequestBody RegisterRequest registerRequest){
		User user = new User(registerRequest.getName(), registerRequest.getEmail(), registerRequest.getPassword(), Set.of(new Role("USER")));
				
		User u = userService.createUser(user);
		UserDto userDto = mapperClass.mapUserDto(u);
		return ResponseEntity.ok(userDto);
	}
}
