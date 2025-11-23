package codingsikho;

class van {
	int music, drive, stop;
	van()
	{
		System.out.println("All type of van belongs to me");
	}

}

class wheel3 extends van {
	//int wheel = 3;

	void threeWheelwer() {
		System.out.println("this is 3 wheelar van and is child of van");
	}
}

class wheel4 extends van {
	//int wheel = 4;

	void fourWheelwer() {
		System.out.println("this is 4 wheelar it is also a child of van");
	}


}

public class Inharit {

	public static void main(String[] args) {
		wheel4 w4=new wheel4();
		w4.fourWheelwer();
		wheel3 w3=new wheel3();
		w3.threeWheelwer();
		

	}

}
