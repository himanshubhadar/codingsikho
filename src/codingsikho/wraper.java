package codingsikho;

public class wraper {

	public static void main(String[] args) {
		int x=Integer.parseInt("123");
		Integer i= Integer.valueOf("10111",2); // converting binary to decimal this can be only in Integer class not in Double andFloat
		int j= i.intValue();
		System.out.println("value of x" + x);
		System.out.println(j);
		

	}

}
