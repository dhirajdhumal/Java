package Practice.PreDefineInterface.Supplier;

import java.util.function.Supplier;

public class ReturnString {
	public static void main(String[] args) {
		Supplier<String> s = ()->"Dhiraj Babasaheb Dhumal";
		String fullName = s.get();
		System.out.println(fullName);
	}
}
