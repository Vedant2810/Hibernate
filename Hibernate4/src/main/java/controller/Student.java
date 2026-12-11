package controller;

import org.hibernate.mapping.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Student {
	@Id
private int s_id;
private String s_name;
private char s_sec;
public int getS_id() {
	return s_id;
}
public void setS_id(int s_id) {
	this.s_id = s_id;
}
public String getS_name() {
	return s_name;
}
public void setS_name(String s_name) {
	this.s_name = s_name;
}
public char getS_sec() {
	return s_sec;
}
public void setS_sec(char s_sec) {
	this.s_sec = s_sec;
}

@ManyToMany
List l2;
public List getL2() {
	return l2;
}
public void setL2(List l2) {
	this.l2 = l2;
}
}
