package codingsikho;

class Himanshu {
	
	
	void leavin()
	{
		
System.out.println("Leaving in relationship");
	}
	
	
	void weds()
	{
System.out.println("Got married");
	}
	
}

public class callingfuntionwithoutstatic {
	int y;
	public static void main(String[] args)
	
	{
		callingfuntionwithoutstatic obj = new callingfuntionwithoutstatic();
		Himanshu R = new Himanshu();
		R.leavin();
		R.weds();
		System.out.println("the value of y is="+obj.y); // default initilization woth 0
	}

}
