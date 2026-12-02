package example.spring.rest;

public class Founder {
	
	private String firstName;
	private String lastName;
	private int age;
	

	public Founder() {
		// TODO Auto-generated constructor stub
	}


	public Founder(String firstName, String lastName , int age) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
	}


	
	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}


	public String getLastName() {
		return lastName;
	}


	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	

	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	@Override
	public String toString() {
		return "Founder [firstName=" + firstName + ", lastName=" + lastName + ", age=" + age + "]";
	}
	
	
	

}
