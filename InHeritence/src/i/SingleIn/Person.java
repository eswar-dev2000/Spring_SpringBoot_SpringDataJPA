package i.SingleIn;

public class Person {
    
	public String name;
	public int age;
	
	public  Person() {
		System.out.println(" persorn 0 -pram construcor");
	}

	public Person(String name, int age) {
		super();
		this.name = name;
		this.age = age;
		System.out.println("Name of person"+name);
		System.out.println("Name of age"+age);
	}
	
	public void regPer() {
		System.out.println("Person register");
	}
	
}
