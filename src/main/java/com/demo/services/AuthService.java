package com.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.models.AuthUser;
import com.demo.repository.AuthUserRepository;
import com.demo.utils.JwtUtil;

@Service
public class AuthService{

	private final AuthUserRepository authUserRepository;

	@Autowired
	public AuthService(AuthUserRepository authUserRepository) {
		this.authUserRepository = authUserRepository;
	}

	public AuthUser register(String userId, String email, String password) {
		AuthUser existing = authUserRepository.findByEmail(email);
		if (existing != null) {
			throw new IllegalArgumentException("Email đã tồn tại");
		}
		AuthUser user = new AuthUser(userId, email, password);
		return authUserRepository.save(user);
	}

	public String login(String email, String password) {
		AuthUser user = authUserRepository.findByEmail(email);
		if (user == null) {
			throw new IllegalArgumentException("Sai email hoặc mật khẩu");
		}
		if (!user.getPassword().equals(password)) {
			throw new IllegalArgumentException("Sai email hoặc mật khẩu");
		}
		return JwtUtil.generateToken(user.getUserId(), 3600_000);
	}

	public boolean verifyToken(String token) {
		return JwtUtil.verifyToken(token);
	}

	public String getSubject(String token) {
		return JwtUtil.getSubject(token);
	}
}