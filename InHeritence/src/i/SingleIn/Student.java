package i.SingleIn;
//Inherated class from person
public class Student extends Person {
   public String  branch ;
   public int fees ;
   public Student(String branch, int fees) {
	super();
	this.branch = branch;
	this.fees = fees;
   }
   
   public void stuReg() {
	   
	   System.out.println("Student register Sucessfully:: ");
   }

   @Override
   public String toString() {
	return "Student [branch=" + branch + ", fees=" + fees + ", name=" + name + ", age=" + age + "]";
   }
}
