package Practice.PreDefineInterface.Function;

import java.util.function.Function;

public class ReturnEmailValidOrNot {
	public static void main(String[] args) {
		Function<String, Boolean> e = i -> i.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
		
		Boolean ans = e.apply("dhirajdh9421@gmail.com");
		System.out.println(ans);
	}
}
