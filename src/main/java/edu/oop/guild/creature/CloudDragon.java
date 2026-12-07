package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

public class CloudDragon extends Creature {
	public CloudDragon() {
		super.name = "Nimbus the Cloud Dragon";
		super.carryingCapacityKg = 80;
		super.nativeRealm = RealmType.SKY;
	}
}
