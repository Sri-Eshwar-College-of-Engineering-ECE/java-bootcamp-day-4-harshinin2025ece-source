
public class EMPLOYEE1 
{
	String Empname;
	static int count=0;
	
	EMPLOYEE1(String name)
	{
		Empname=name;
		count++;
	}
	void display()
	{
		System.out.println("EMPLOYEE NAME:"+Empname);
	}
	public static void main(String[] args) 
	{
		EMPLOYEE1 E1= new EMPLOYEE1("HARSH");
		EMPLOYEE1 E2= new EMPLOYEE1("MAX");
		
		E1.display();
		E2.display();
		
		System.out.println("TOTAL EMPLOYEES :"+count);
		
		

	}

}
