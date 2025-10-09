class Rect{
	int length;
	int breadth;
	
	
	  Rect(int l , int b)
	  {
		length = l;
		breadth = b;
	  }
		
	  int Area()
	  {
		return length*breadth;
	  }
	}

public class Rectangle {

	public static void main(String[] args)
	{
		Rect r = new Rect(4,5);
		Rect r1 = new Rect(5,8);
		
		
		System.out.println("Area of First Rectangle is "+r.Area());
		System.out.println("Area of First Rectangle is "+r1.Area());
		
	}

}
