package com.ui;

import java.util.Scanner;

import com.model.UserBean;
import com.repository.UserRepository;

public class UserUI {

	UserRepository userRepo;
	Scanner scan = new Scanner(System.in);

	public void showMessage() {
		System.out.println("--------Welcome--------");
		System.out.println("\n1. Create Account\n2. Login");
		System.out.println();
		System.out.print("Choose Option : ");
		int option = scan.nextInt();

		switch (option) {
		case 1:
			createUser();
			break;
		case 2:
			loginUser();
			break;
		default:
			System.out.println("Exit System");
		}
	}

	public void loginUser() {
		System.out.print("Enter ID(USR_) : ");
		String id = scan.next();
		userRepo = new UserRepository();
	 	UserBean obj = userRepo.getbyUserId(id);
	 	if(obj==null) {
	 		System.out.println("No User Found!");
	 	}else {	 		
	 		int i=userRepo.checkInUser(obj.getId());
	 		if(i>0) {
	 			System.out.println("Welcome "+obj.getUserName());
	 		}else {
	 			System.out.println("Already Login!...\nLogout(3)");
	 			int option = scan.nextInt();
	 			switch (option) {
				case 3: userRepo.checkOutUser(obj.getId());
				showMessage();
				break;
				default:
					System.out.println("");
				}
	 		}
	 	}
	}

	public void createUser() {

		System.out.println("Enter Name : ");
		String name = scan.nextLine();

		System.out.println("Enter gender : ");
		String gender = scan.next();

		UserBean user = new UserBean(name, gender, getUserId());
		userRepo = new UserRepository();
		int userId = userRepo.createUser(user);
		String id = userRepo.getUserId(userId);
		System.out.println("Create Successfull!");
		System.out.println("Your ID : " + id);

	}

	public String getUserId() {
		int rows = 0;
		userRepo = new UserRepository();
		rows = userRepo.getUserRowsCount();
		if (rows != 0) {
			return "USR" + (rows + 1);
		} else {
			return "USR1";
		}

	}
}
