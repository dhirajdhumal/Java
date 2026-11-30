package Practice.PreDefineInterface.Function;

import java.util.function.Function;

public class ReturnIntegerSquare {
	public static void main(String[] args) {
		Function<Integer,Integer> s = (i)->i*i;
		
		for(int i=1; i<=10; i++) {
			System.out.println(s.apply(i));
		}
		
	}
}
