package codingsikho;

public class Commandlineargument {
	static int s=0;

	public static void main(String[] args) {
		/*
		 * System.out.println(args[0]); System.out.println(args[1]);
		 * System.out.println(args[2]); System.out.println(args[3]);
		 * System.out.println(args[4]);
		 */
		
		/*
		 * for(int i = 0; i < args.length; i++) { System.out.println(args[i]); }
		 */
		
		for(int i = 0; i<args.length;i++)
		{
			 s= s + Integer.parseInt(args[i]);
			
		}
		System.out.println("Aversge of given number=" + s/args.length);
	}

}
