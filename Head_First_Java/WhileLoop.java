public class WhileLoop{
	public static void main(String argv[]){
		int a=1;
		System.out.println("Before the while loop.");
		while(a<=5){
			System.out.println("In the while loop");
			System.out.println("The value of a is"+a);
			a=a+1;
		}
		System.out.println("After the while loop");
	}
}