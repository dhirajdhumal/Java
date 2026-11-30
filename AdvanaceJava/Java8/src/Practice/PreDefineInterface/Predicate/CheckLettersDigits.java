package Practice.PreDefineInterface.Predicate;

import java.util.function.Predicate;

public class CheckLettersDigits {
	public static void main(String[] args) {
		Predicate<String> st = (i)->{
			return i.matches("[a-z0-9]+");
		};
		
		boolean ans = st.test("dirj24   ");
		System.out.println(ans);
	}
}
