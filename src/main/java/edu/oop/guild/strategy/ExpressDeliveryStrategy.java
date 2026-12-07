package edu.oop.guild.strategy;

import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;

public class ExpressDeliveryStrategy implements DeliveryCostStrategy {
	@Override
	public int estimateCoins(DeliveryRequest request) {
		Objects.requireNonNull(request);
		
		int estimate = 4 * request.getDistanceLeagues() * request.getWeightKg() - 1;
		if (request.isFragile()) estimate += 10;
		return estimate;
	}
}
