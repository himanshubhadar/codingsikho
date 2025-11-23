package package1;

public class Class1 {
	public void sumConcatinate()
	{
		int x=5;
		int y=10;
				System.out.println("addition of x and y=" +x+y); // by default java store value in string form so it will return 510
	}
	
	public void sum()
	{
		int x=5;
		int y=10;
				System.out.println("addition of x and y=" +(x+y)); // by default java store value in string form so it will return 510
	}
	
	public void sumInt() {        // fid sum with Integer wrapper class with valueOf function
		int x = 5;
		int y = 10;
		int z = Integer.valueOf(x+y);
		System.out.println("addition of x and y=" + z); // this will return the value of x+y
	}

}
