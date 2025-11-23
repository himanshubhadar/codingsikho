package codingsikho;

import java.util.Scanner;

class Account{
	int bal;
	Account(int b)
	{
		bal=b;
		
	}
	
boolean	isSufficientBal(int w)
	{
		if(bal>w)
		{
			return true;
		}
		else {
			return false;
		}
	}

void withdraw(int amt , String g1)
{
	bal=bal-amt;
	System.out.println(g1+ "Transaction successfull:-"+ amt);
	System.out.println(g1+ "Current balence:-"+ bal);
}
}


class Customer implements Runnable{
	Account x1;
	String m1;
	
	Customer(Account j1, String h1){
		x1=j1;
		m1=h1;
	}
	public void run()
	{
		Scanner s1=new Scanner(System.in);
		synchronized(x1) 
		{
		System.out.print("Enter amout to withdrow for:-" + m1 + "\n");
		int amt=s1.nextInt();
		if (x1.isSufficientBal(amt)) {
			
			x1.withdraw(amt,m1);
		}
		
		else {
			System.out.println("insufficient balence");
		}
	}
	}
	
}


public class ThreadSyncronisation {

	public static void main(String[] args) {
		
		Account a1=new Account(10000);
		Customer c1=new Customer(a1, "Himanshu");
		Customer c2=new Customer(a1, "Rekha");
		Thread t1=new Thread(c1);
		Thread t2=new Thread(c2);
		t1.start();
		t2.start();
		

	}

}
