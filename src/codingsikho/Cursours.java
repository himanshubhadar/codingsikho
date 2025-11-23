package codingsikho;
import java.util.*;
public class Cursours {

	public static void main(String[] args) {
		
    Vector v1=new Vector();
    {
    	v1.add("A");
    	v1.add("B");
    	v1.add("C");
    	v1.add("D");
    	v1.add("E");
    	v1.add("F");
    	ListIterator l1 =v1.listIterator();
    	while(l1.hasNext()) {
    		System.out.println(l1.next());  		
    	}
    	while(l1.hasPrevious()) {
    		System.out.println(l1.previous());
    	}
    	
    	
    	
		/*
		 * Iterator e1=v1.iterator(); //Cursor while(e1.hasNext()) { String
		 * S1=(String)e1.next(); if(S1=="D" || S1=="A") { e1.remove(); }
		 * System.out.println(e1.next()); }
		 */
		/*
		 * Enumeration k1= v1.elements(); while(k1.hasMoreElements()) { //Enumeration
		 * function System.out.println(k1.nextElement()); //Enumeration function }
		 */
    }
	}

}
