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
	

}
