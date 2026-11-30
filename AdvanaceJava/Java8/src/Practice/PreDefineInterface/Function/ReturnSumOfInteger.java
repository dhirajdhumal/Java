package Practice.PreDefineInterface.Function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Function;

public class ReturnSumOfInteger {
	public static void main(String[] args) {
		Function<ArrayList<Integer>, Integer> a = (i)->{
			int sum = 0;
			for(int b:i) {
				sum+=b;
			}
			return sum;
		};
		
		ArrayList<Integer> list = new ArrayList(Arrays.asList(1,2,3,4,5));
		
		Integer ans = a.apply(list);
		System.out.println(ans);
		
		
		
	}
}
