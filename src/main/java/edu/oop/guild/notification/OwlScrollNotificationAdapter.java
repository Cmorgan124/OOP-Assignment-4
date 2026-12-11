package edu.oop.guild.notification;

import java.util.Objects;
import edu.oop.guild.model.DeliveryPlan;

public class OwlScrollNotificationAdapter implements NotificationChannel {
	private final LegacyOwlScroll owlScroll;
	
	public OwlScrollNotificationAdapter(LegacyOwlScroll owlScroll) {
		this.owlScroll = Objects.requireNonNull(owlScroll, "LegacyOwlScroll cannot be null.");
	}
	
	@Override
	public String send(DeliveryPlan plan) {
		Objects.requireNonNull(plan, "Plan cannot be null.");
		
		String recipient = formatRealm(plan);
		String inscription = buildInscription(plan);
		return owlScroll.dispatchScroll(recipient, inscription);
	}
	
	private String formatRealm(DeliveryPlan plan) {
		return plan.getRequest().getDestinationRealm().displayName();
	}
	
	private String buildInscription(DeliveryPlan plan) {
		return plan.getCourier().name() + " delivers " + plan.getSealedLabel() + " for " + plan.getPriceInCoins() + " coins";
	}
}
