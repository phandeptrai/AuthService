package com.demo.models;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;


@Document(collection = "auth_users")
public class AuthUser {
    @Id
    private String userId;       // khóa tham chiếu User.id
    private String email;
    private String password;     // lưu thẳng hoặc hash nếu muốn demo đơn giản
    
    
	public AuthUser() {
		super();
	}


	public AuthUser(String userId, String email, String password) {
		super();
		this.userId = userId;
		this.email = email;
		this.password = password;
	}


	public String getUserId() {
		return userId;
	}


	public void setUserId(String userId) {
		this.userId = userId;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}     
    
	
    
    
}

