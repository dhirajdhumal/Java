package Practice.PreDefineInterface.Function;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Function;

public class ReturnStringInUppercase {
	public static void main(String[] args) {
		Function<String, String> s = (i)->i.toUpperCase();
		
		List<String> students = new ArrayList<>(Arrays.asList("Dhiraj", "Jay", "Suyash", "Adesh", "Vedant"));
		
		for(String student:students) {
			String ans = s.apply(student);
			System.out.println(ans);
		}
	}
}
