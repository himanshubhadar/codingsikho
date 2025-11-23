package codingsikho;

import java.util.*;

public class Collection2 {

	public static void main(String[] args) {
		LinkedList l1=new LinkedList();
		l1.addFirst("Himanshu");
		l1.addLast("Pdai kr le bhai");
		l1.add(1,"Bhai"); //Collecton funstion
		System.out.println(l1.get(1));
		System.out.println(l1.getFirst());
		System.out.println(l1.getLast());
		Stack s1=new Stack();  //stack
		s1.push(10);
		s1.push(20);
		s1.push(30);
		s1.push(40);
		System.out.println(s1.search(30));
		
	}

}
