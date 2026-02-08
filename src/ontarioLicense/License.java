package ontarioLicense;

public class License {

	int minimumAge = 16;
	int age;

	boolean writtenTest;
	boolean cityRoadTest;
	boolean highwayTest;
	boolean visionTest;
	boolean groupSession;

	// G1 = written test passes
	// G2 = city road drive test pass
	// G = highway road test pass;

	void licenseIssue() {
		if (age >= 1) {
			if (age < 150) {
				if (age >= minimumAge) {
					if (writtenTest == true) {
						if (cityRoadTest == true) {
							if (highwayTest == true) {
								System.out.println("License issued - G");
							} else {
								System.out.println("License issued - G2");
							}
						} else {
							System.out.println("License issued - G1");
						}
					} else {
						System.out.println("No license issued - Written test not passed");
					}
				} else {
					System.out.println("Person not qualified");
				}
			} 
		}else
			System.out.println("Invalid Input");

	}
}
