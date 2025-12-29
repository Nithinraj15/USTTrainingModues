package com.ust.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class VehicleService {
	@Autowired
	private Vehicle carVeh;
	@Autowired
	@Qualifier ("bike")
	private Vehicle bikeVeh;
	
	public void showVehicle() {
		carVeh.service();
		bikeVeh.service();
	}

}
