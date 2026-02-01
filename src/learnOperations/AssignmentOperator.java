package learnOperations;

public class AssignmentOperator {

	int age = 25;

	void findAgeAfter5Years() {
//		int finalAge = age+5; 
//		System.out.println("Age after 5 years = "+finalAge);

		age += 5; // add equal to operator
		System.out.println("Age after 5 years = " + age);

	}

	void findAgeBefore10years() {

		age -= 10;
		System.out.println("Age before 10 years = " + age);

		// *= , /= and %=
	}

	int salary = 2000;

	void findAnnualSalary() {

		salary *= 12;
		System.out.println("Annual Salary is = " + salary);

	}

	int loan = 500000;

	void monthlypayment() {

		loan /= 12;

		System.out.println("Monthly Payment is = " + loan);

	}
}
