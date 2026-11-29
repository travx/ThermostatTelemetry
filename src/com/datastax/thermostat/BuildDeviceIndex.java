package com.datastax.thermostat;

public class BuildDeviceIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DataStaxCluster db = new DataStaxCluster("127.0.0.1", "thermostattest");
		
		db.buildDeviceIndex();
		
		System.out.println("Done");
		System.exit(0);
	}

}
