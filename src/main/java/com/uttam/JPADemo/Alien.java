package com.uttam.JPADemo;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Alien {
@Id
	private int aid;
	private String Name;
	private String color;
	public int getAid() {
		return aid;
	}
	public void setAid(int aid) {
		this.aid = aid;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	@Override
	public String toString() {
		return "Alien [aid=" + aid + ", Name=" + Name + ", color=" + color + "]";
	}
	
	
	
}
