package oops;

public class Instagram {
	String username;
	String password;

	Instagram(String username) {
		this.username = username;
	}

	Instagram(String username, String password) {
		this(username);
		this.password = password;
	}
}
