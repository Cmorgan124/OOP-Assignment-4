package edu.oop.guild.model;

import java.util.Objects;

import edu.oop.guild.model.PackageType;
import edu.oop.guild.model.RealmType;

public class DeliveryRequest {
	private PackageType packageType;
	private int weightKg;
	private int distanceLeagues;
	private RealmType destinationRealm;
	private boolean fragile;
	
	public DeliveryRequest(PackageType packageType, int weightKg, int distanceLeagues, RealmType destinationRealm, boolean fragile) {
		this.packageType = Objects.requireNonNull(packageType);
		if (weightKg <= 0) throw new IllegalArgumentException();
		this.weightKg = weightKg;
		if (distanceLeagues <= 0) throw new IllegalArgumentException();
		this.distanceLeagues = distanceLeagues;
		this.destinationRealm = Objects.requireNonNull(destinationRealm);
		this.fragile = fragile;
	}
	
	public PackageType getPackageType() {
		return packageType;
	}
	
	public int getWeightKg() {
		return weightKg;
	}
	
	public int getDistanceLeagues() {
		return distanceLeagues;
	}
	
	public RealmType getDestinationRealm() {
		return destinationRealm;
	}
	
	public boolean isFragile() {
		return fragile;
	}
}
