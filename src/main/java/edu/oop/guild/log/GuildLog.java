package edu.oop.guild.log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GuildLog {
	
	private final List<String> logEntries;
	
	private GuildLog() {
		if (GuildLog.getInstance() != null) {
			throw new IllegalArgumentException("Instance already exists.");
		}
		this.logEntries = new ArrayList<>();
	}
	
	private static final class Holder {
		private static final GuildLog INSTANCE = new GuildLog();
	}
	
	public static GuildLog getInstance() {
		return Holder.INSTANCE;
	}
		
	public void record(String entry) {
		if(entry == null) {throw new NullPointerException("Entries can't be null");}
		logEntries.add(entry);
	}
	
	public int size() {
		return logEntries.size();
	}
	
	public List<String> entries(){
		return Collections.unmodifiableList(logEntries);
	}
	
	public void clear() {
		logEntries.clear();
	}
}
