package com.kan.kanCake.vo;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class RegisterUser {
private int user_id;
private String first_name;
private String last_name;
private String email_id;
private String password;
private LocalDate date_of_birth;
private String gender;
private String city;
private LocalDateTime created_at;
private LocalDateTime updated_at;
public int getUser_id() {
	return user_id;
}
public void setUser_id(int user_id) {
	this.user_id = user_id;
}
public String getFirst_name() {
	return first_name;
}
public void setFirst_name(String first_name) {
	this.first_name = first_name;
}
public String getLast_name() {
	return last_name;
}
public void setLast_name(String last_name) {
	this.last_name = last_name;
}
public String getEmail_id() {
	return email_id;
}
public void setEmail_id(String email_id) {
	this.email_id = email_id;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public LocalDate getDate_of_birth() {
	return date_of_birth;
}
public void setDate_of_birth(LocalDate date_of_birth) {
	this.date_of_birth = date_of_birth;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public LocalDateTime getCreated_at() {
	return created_at;
}
public void setCreated_at(LocalDateTime created_at) {
	this.created_at = created_at;
}
public LocalDateTime getUpdated_at() {
	return updated_at;
}
public void setUpdated_at(LocalDateTime updated_at) {
	this.updated_at = updated_at;
}

}
