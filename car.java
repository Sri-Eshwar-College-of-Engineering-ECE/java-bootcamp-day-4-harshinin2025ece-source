
public class car {
	
	String brand;
	float price;

	static String company ="tcs motors";
	
	car(String b, float p)
	{
		brand=b;
		price=p;
	}
	
	void display()
	{
		System.out.println("COMPANY:"+company);
		System.out.println("BRAND:"+brand);
		System.out.println("PRICE:"+price);
		System.out.println();
	}
	public static void main(String[] args) 
	{
		car c1 = new car("Toyota", 1200000);
        car c2 = new car("Honda", 1500000);
        car c3 = new car("Hyundai", 1000000);

        c1.display();
        c2.display();
        c3.display();
		
		
	}

}
