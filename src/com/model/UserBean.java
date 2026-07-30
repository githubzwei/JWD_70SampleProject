package com.model;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserBean {

	private int id;
	private String userName;
	private String gender;
	private String userId;
	
	public UserBean(String userName, String gender,String userId) {
		super();
		this.userName = userName;
		this.gender = gender;
		this.userId = userId;
	}
	
	
	
	
}
