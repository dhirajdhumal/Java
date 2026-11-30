package Practice.PreDefineInterface.Supplier;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Supplier;

public class ReturnArrayList {
	public static void main(String[] args) {
		Supplier<ArrayList<Integer>> a = ()->{
			return new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));
		};
		
		ArrayList<Integer> list = a.get();
		System.out.println(list);
	}
}
