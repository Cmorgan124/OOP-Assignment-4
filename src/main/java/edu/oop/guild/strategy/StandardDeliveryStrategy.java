package edu.oop.guild.strategy;

import java.util.Objects;

import edu.oop.guild.model.DeliveryRequest;

public class StandardDeliveryStrategy implements DeliveryCostStrategy {
	@Override
	public int estimateCoins(DeliveryRequest request) {
		Objects.requireNonNull(request);
		
		int estimate = (request.getDistanceLeagues() + request.getWeightKg()) * 3;
		if (request.isFragile()) estimate += 5;
		return estimate;
	}
}
