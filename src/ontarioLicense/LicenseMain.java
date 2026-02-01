package ontarioLicense;

import java.util.Scanner;

public class LicenseMain {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		License personLicense = new License();

		System.out.println("Enter age");
		personLicense.age = sc.nextInt();

		if (personLicense.age >= 16) {
			System.out.println("Written test passed?");
			personLicense.writtenTest = sc.nextBoolean();
		}

		if (personLicense.writtenTest == true) {
			System.out.println("City road test passed?");
			personLicense.cityRoadTest = sc.nextBoolean();
		}

		if (personLicense.cityRoadTest == true) {
			System.out.println("Highway test passed?");
			personLicense.highwayTest = sc.nextBoolean();
		}

		personLicense.licenseIssue();

	}

}
