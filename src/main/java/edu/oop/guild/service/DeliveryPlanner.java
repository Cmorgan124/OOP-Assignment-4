package edu.oop.guild.service;

import edu.oop.guild.creature.Creature;
import edu.oop.guild.factory.RealmFactory;
import edu.oop.guild.log.GuildLog;
import edu.oop.guild.model.DeliveryPlan;
import edu.oop.guild.model.DeliveryRequest;
import edu.oop.guild.seal.PackageSeal;
import edu.oop.guild.strategy.DeliveryCostStrategy;

public class DeliveryPlanner {
	   private final RealmFactory realmFactory;
	    private final DeliveryCostStrategy deliveryCostStrategy;
	    private final GuildLog guildLog;
	
	    public DeliveryPlanner(RealmFactory realmFactory, DeliveryCostStrategy deliveryCostStrategy, GuildLog guildLog) {
	        if (realmFactory == null || deliveryCostStrategy == null || guildLog == null) 
	        {
	            throw new NullPointerException("Arguments cannot be null");
	        }
	        this.realmFactory = realmFactory;
	        this.deliveryCostStrategy = deliveryCostStrategy;
	        this.guildLog = guildLog;
	    }
	

	    public DeliveryPlan plan(DeliveryRequest request) {
	        if (request == null) {
	            throw new NullPointerException("DeliveryRequest cannot be null");
	        }
	        int estimatedCost = deliveryCostStrategy.estimateCoins(request);
	        Creature courier = realmFactory.createCourier();
	        if(courier.canCarry(request) == false) {
	            throw new IllegalStateException("Courier cannot carry the package.");
	        }
	        PackageSeal seal = realmFactory.createSeal();
	        String label = seal.apply(request.getPackageType().label() + " to " + request.getDestinationRealm().displayName());
	        DeliveryPlan plan = new DeliveryPlan(request, courier, label, estimatedCost);
	        guildLog.record(plan.summary());

	        return plan;
	    }
	    
}
