package edu.oop.guild.model;

public enum RealmType {
	SKY("Sky Kingdom"),
	UNDERGROUND("Underground Market");
	
	private final String name;
	
	private RealmType (String name) {
		this.name = name;
	}
	public String displayName() {
		return name;
	}
}
