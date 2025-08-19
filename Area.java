import java.util.Scanner;
class rec{
	int len=0;
	int breadth=0;

	void setDim(int x, int y)
	{
		len=x;
		breadth=y;
	}
	int getArea()
	{
		return len*breadth;
	}
}
public class Area {
	
	public static void main(String[] args) {
        
		Scanner sc = new Scanner(System.in);
		rec c=new rec();
		c.setDim(4,5);
		System.out.println("Enter the Length of Reactangle:");
		int l = sc.nextInt();
		System.out.println("Enter the Breadth of Reactangle:");
		int b = sc.nextInt();
		c.setDim(l,b);
		System.out.println("Area of Rectange :" +c.getArea());
		

	}

}
