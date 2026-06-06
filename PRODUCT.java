
public class PRODUCT 
{
	int pid;
	String productName;
	
	static int total=0;
	
	PRODUCT(int id,String name)
	{
		pid=id;
		productName=name;
		total++;
		
	}
	void display()
	{
		System.out.println("Product ID: " + pid);
        System.out.println("Product Name: " + productName);
	}

	public static void main(String[] args) 
	{
		PRODUCT p1  = new PRODUCT(121,"LAPTOP");
		PRODUCT p2  =new PRODUCT(122,"MOTOR");
		
		p1.display();
		System.out.println();
		
		p2.display();
		
		
		

	}

}
