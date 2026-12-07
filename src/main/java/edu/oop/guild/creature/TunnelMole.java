package edu.oop.guild.creature;

import edu.oop.guild.model.RealmType;

public class TunnelMole extends Creature {
	public TunnelMole() {
		super.name = "Grumble the Tunnel Mole";
		super.carryingCapacityKg = 30;
		super.nativeRealm = RealmType.UNDERGROUND;
	}
}
