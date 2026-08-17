package com;

import java.util.Arrays;

public class TestDriver {
	
	public static void main(String[] args) {
		
	
	Travel travel = new Travel();
	System.out.println(travel.isCarDriver(new Driver("car",123,"ramana",100)));
	System.out.println(travel.retriveByDriverId(new Driver[] {(new Driver("car",123,"ramana",100)),(new Driver("auto",124,"rama",150))}, 123));
	System.out.println(travel.retriveCountOfDrivers(new Driver[] {(new Driver("car",123,"ramana",100)),(new Driver("auto",124,"rama",150)),(new Driver("car",125,"ramaya",200)),(new Driver("car",126,"ram",150))}, "car"));
	Driver[] result = travel.retriveDriver(new Driver[] {(new Driver("car",123,"ramana",100)),(new Driver("auto",124,"rama",150)),(new Driver("car",125,"ramaya",200)),(new Driver("car",126,"ram",150))}, "car");
	System.out.println(Arrays.toString(result));
	System.out.println(travel.maximumDistanceTravelledDriver(new Driver[] {(new Driver("car",123,"ramana",100)),(new Driver("auto",124,"rama",150)),(new Driver("car",125,"ramaya",200)),(new Driver("car",126,"ram",150))}));

	}

}
