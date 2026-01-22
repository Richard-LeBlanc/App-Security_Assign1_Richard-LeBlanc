package Student;

import java.lang.IllegalArgumentException;

/*
 * Model --/ Entity class is here...
 */

public class RegisterForm {
	
private String user_id;
private String password;
private String name;
private String address;
private String country;
private String postal_code;
private String email;
private String sex;
private String language;
private String about;

public String getUser_id() {
	return user_id;
}
public void setUser_id(String user_id) {
	this.user_id = user_id;
}

public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}

public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}

public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}

public String getCountry() {
	return country;
}
public void setCountry(String country) {
	this.country = country;
}

public String getPostal_code() {
	return postal_code;
}
public void setPostal_code(String postal_code) {
	this.postal_code = postal_code;
}

public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}

public String getSex() {
	return sex;
}
public void setSex(String sex) {
	this.sex = sex;
}

public String getLanguage() {
	return language;
}
public void setLanguage(String language) throws IllegalArgumentException {
	if (language == null) {
		throw new IllegalArgumentException("language must be selected");
	}
	this.language = language;
}

public String getAbout() {
	return about;
}
public void setAbout(String about) {
	this.about = about;
}

@Override
public String toString() {
	return "User " + user_id +
			" has enrolled with the following data.\nPassword: " + password +
			"\nName: " + name +
			"  Address: " + address +
			"  Country: " + country +
			"\nPostal Code: " + postal_code +
			"  Email: " + email +
			"  Sex: " + sex +
			"  Language: " + language +
			"\nTheir comment was:\n" + about;
}


}