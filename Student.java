import java.util.Scanner;

public class Student {
	
	int roll;
	String name; 
	

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in); 
		Student s = new Student();
		
		System.out.print("Enter the Name Of Student:");
		s.name = sc.nextLine();
		
		System.out.print("Enter the Roll Of Student:");
		s.roll  = sc.nextInt();
		
		System.out.println("Name :"+s.name);
		System.out.println("Roll No :"+s.roll);
		

	}

}
