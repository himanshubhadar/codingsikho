package codingsikho;

class construct {
	construct() {
		int a = 2;
		int b = 3;
		int c = a + b;
		System.out.println(c);
	}

}

class ParamConstruct {

	ParamConstruct(int x, int y) {

		int i = x;
		int j = y;

		System.out.println("paramiterised constructor and the value is =" + i + "  , " + j);

	}
}

public class Consturc {

	public static void main(String[] args) {
		construct c1 = new construct();
		ParamConstruct p1 = new ParamConstruct(6, 7);

	}

}
