package edu.oop.guild.strategy;

import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.model.PackageType;

public class CarefulDeliveryStrategy implements DeliveryCostStrategy {
	@Override
	public int estimateCoins(DeliveryRequest request) {
		Objects.requireNonNull(request);
		
		int estimate = request.getDistanceLeagues() * 10 + request.getWeightKg() * 4;
		
		if (request.getPackageType() == PackageType.POTION) estimate += 5;
		else if (request.getPackageType() == PackageType.ARTIFACT) estimate += 17;
		
		return estimate;
	}
}
