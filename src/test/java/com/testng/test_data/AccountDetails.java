package com.testng.test_data;

public class AccountDetails {
	
	public String userName;
	public String password;
	public String accessLevel;
	public String fullName;
	public String descriptions;
	
	// Account details object
	public AccountDetails (String account) {
		switch (account) {
		case "site-admin": 
			userName = "omitted1@yahoo.com";
			password = "omitted";
			accessLevel = "site admin";
			fullName = "Jan Michael Kagaoan";
			descriptions = "seeded site admin user";
			break;
		case "space-admin": 
			userName = "omitted2@yahoo.com";
			password = "omitted";
			accessLevel = "space admin";
			fullName = "Jan Michael Kagaoan";
			descriptions = "seeded space admin user";
			break;
		case "Basic - Ironman": 
			userName = "omitted3@gmail.com";
			password = "omitted";
			accessLevel = "Basic User";
			fullName = "Ironman Automation";
			descriptions = "user-no-group-with-restriction-access";
			break;
		case "Basic - Thor": 
			userName = "omitted4@gmail.com";
			password = "omitted";
			accessLevel = "Basic User";
			fullName = "Thor Automation";
			descriptions = "user-no-group-without-restriction-access";
			break;
		case "Basic - Hulk": 
			userName = "omitted5@gmail.com";
			password = "omitted";
			accessLevel = "Basic User";
			fullName = "Hulk Automation";
			descriptions = "user-in-group-with-restriction-access";
			break;
		case "Basic - Captain America": 
			userName = "omitted6@gmail.com";
			password = "omitted";
			accessLevel = "Basic User";
			fullName = "Captain Automation";
			descriptions = "user-in-group-without-restriction-access";
			break;
		default:
			userName = "omitted7@yahoo.com";
			password = "omitted";
			accessLevel = "site admin";
			fullName = "Naj Site Admin";
			descriptions = "seeded site admin user";

		}
	}

}
