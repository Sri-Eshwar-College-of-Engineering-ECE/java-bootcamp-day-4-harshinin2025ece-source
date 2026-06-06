
public class STUDENT1 {

	int Rollno;  //instance variables
	String Name;
	
	public void display()
	{
		System.out.println("Name:"+Name);
		System.out.println("Roll No:"+Rollno);
		
	}
	public static void main(String[] args) {
		
		 STUDENT1 s1=new STUDENT1();  //OBJECT CREATION
		 s1.Rollno=23;
		 s1.Name="HARSH";
		 s1.display();  //METHOD ACCESSING

	}

}
