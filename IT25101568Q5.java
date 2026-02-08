class Calculator {
	
	public static int add(int a, int b) {
		return a+b;
	}
	
	public static int multiply(int a, int b) {
		return a*b;
	}
	
	public static int square(int a) {
		return a*a;
	}
}

public class IT25101568Q5 {
	
	public static void main(String[] args) {
		
		int part1 = Calculator.multiply(3, 4);
		int part2 = Calculator.multiply(5, 7);
		
		int sum1 = Calculator.add(part1, part2);
		
		int result1 = Calculator.square(sum1);
		
		System.out.print("\nAnswer for (3 * 4 + 5 * 7)^2 is: " + result1);
		
		int sum2 = Calculator.add(4, 7);
		int sum3 = Calculator.add(8, 3);
		
		int sqr1 = Calculator.square(sum2);
		int sqr2 = Calculator.square(sum3);
		
		int result2 = Calculator.add(sqr1, sqr2);
		
		System.out.print("\nAnswer for (4 + 7)^2 + (8 + 3)^2 is: " + result2);
		
		System.out.println("");
	}
}