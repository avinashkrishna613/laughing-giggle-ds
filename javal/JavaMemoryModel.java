package javal;

class Test {
	private int a = 10;
	private int b = 20;
	void setA(int a) {this.a = a;}
	void setB(int b) {this.b = b;}
	int getA() {return this.a;}
	int getB() {return this.b;}
}

public class JavaMemoryModel {
	public static void main(String[] args) {
		// when we create an object, what happens,
		// 1. memory is allocated for the object in heap
		// 2. reference(in stack) is mapped to that memory
		// 3. object gets created and initialized
		Test test = new Test();
	}
}
