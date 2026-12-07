package edu.oop.guild.model;

import java.util.Objects;

import edu.oop.guild.creature.Creature;

public class DeliveryPlan {
	private DeliveryRequest request;
	private Creature courier;
	private String label;
	private int coins;
	
	public DeliveryPlan(DeliveryRequest request, Creature courier, String label, int coins) {
		this.request = Objects.requireNonNull(request);
		this.courier = Objects.requireNonNull(courier);
		this.label = Objects.requireNonNull(label);
		if (coins < 0) throw new IllegalArgumentException();
		this.coins = coins;
	}
	
	public Creature getCourier() {
		return courier;
	}
	
	public int getPriceInCoins() {
		return coins;
	}
	
	public DeliveryRequest getRequest() {
		return request;
	}
	
	public String getSealedLabel() {
		return label;
	}
	
	public String summary() {
		return courier.name() + " delivers " + label + " for " + coins + " coins";
	}
}
