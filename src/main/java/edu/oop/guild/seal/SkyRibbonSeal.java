package edu.oop.guild.seal;

import java.util.Objects;

public class SkyRibbonSeal implements PackageSeal {
	private int durability;
	public SkyRibbonSeal() {
		durability = 7;
	}
	
	@Override
	public int durability() {
		return durability;
	}
	
	@Override
	public String apply(String string) {
		Objects.requireNonNull(string);
		return "☁ " + string + " ☁";
	}
}
