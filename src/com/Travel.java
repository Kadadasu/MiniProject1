package com;

public class Travel {
	
	public boolean isCarDriver(Driver driver) {
		if(driver.getCategory().equals("car"))
			return true;
		return false;
	}
	
	public String retriveByDriverId(Driver[] drivers, int driverId) {
		
		for(int i=0;i<drivers.length;i++)
		{
			if(drivers[i].getDriverId() == driverId) {
				return "Driver name is "+drivers[i].getDriverName()+" beloging to the category "+drivers[i].getCategory()+" travelled "+drivers[i].getTotalDistance()+" KM so far.";
			}
		}
		return null;
	}
	
	public int retriveCountOfDrivers(Driver[] drivers, String category) {
		int count=0;
		for(int i=0;i<drivers.length;i++) {
			
			if(drivers[i].getCategory().equals(category)) {
				count++;
			}
		}
		return count;
	}
	
	public Driver[] retriveDriver(Driver[] drivers, String category) {
		Driver[] res=new Driver[drivers.length];
		int j=0;
		for(int i=0;i<drivers.length;i++)
		{
			if(drivers[i].getCategory().equals(category)) {
				res[j]=drivers[i];
				j++;
			}
		}
		return res;
	}
	
	public Driver maximumDistanceTravelledDriver(Driver[] drivers) {
		double max=0;
		int index=0;
		for(int i=0;i<drivers.length;i++) {
			if(max<drivers[i].getTotalDistance())
			{
				max=drivers[i].getTotalDistance();
				index=i;
			}
		}
		return drivers[index];
	}

}
