package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;
import edu.oop.guild.model.DeliveryRequest;

public abstract class Creature {
	protected String name;
	protected int carryingCapacityKg;
	protected RealmType nativeRealm;
	
	public String name() {
		return name;
	}
	
	public int carryingCapacityKg() {
		return carryingCapacityKg;
	}
	
	public RealmType nativeRealm() {
		return nativeRealm;
	}
	
	public boolean canCarry(DeliveryRequest request) {
		if (request == null) throw new NullPointerException();
		if (request.getWeightKg() > carryingCapacityKg || request.getDestinationRealm() != nativeRealm) return false;
		return true;
	}
}