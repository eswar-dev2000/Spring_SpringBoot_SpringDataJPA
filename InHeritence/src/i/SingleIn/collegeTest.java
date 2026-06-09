package i.SingleIn;

public class collegeTest {
  public static void main(String[] args) {
	Student stu = new Student("Eswar", 20);
	System.out.println(stu.toString());
	//Person p =  new Person(); 
		Person p1 = new Student("ES", 10);
	((Student) p1).stuReg();
	System.out.println();
}
}
