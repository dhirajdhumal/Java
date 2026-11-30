package Practice.PreDefineInterface.Function;

import java.util.function.Function;

public class ReturnStringLength {
	public static void main(String[] args) {
		Function<String, Integer> l = (i)->i.length();
		
		Integer length = l.apply("Dhiraj");
		System.out.println(length);
	}
}
