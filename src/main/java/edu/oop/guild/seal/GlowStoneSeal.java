package edu.oop.guild.seal;

import java.util.Objects;

public class GlowStoneSeal implements PackageSeal {
	private int durability;
	public GlowStoneSeal() {
		durability = 12;
	}
	
	@Override
	public int durability() {
		return durability;
	}
	
	public String apply(String string) {
		Objects.requireNonNull(string);
		return "◆ " + string + " ◆";
	}
}
