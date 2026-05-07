package com.jdc.beans;

public class ZooStaticFactory {
	
	public static Zoo getZoo() {
		return new Zoo();
	}
	
	public static Zoo zooWithAnimals(int count) {
		return new Zoo(count);
	}
}
