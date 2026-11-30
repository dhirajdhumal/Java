package Practice.PreDefineInterface.Supplier;

import java.util.function.Supplier;
import java.util.Random;

public class ReturnInteger {
	public static void main(String[] args) {
		Supplier<Integer> i = ()->{
			
			return new Random().nextInt(1, 101);
		};
		
		for(Integer j=0; j<5; j++) {
			System.out.println(i.get());
		}

	}
}
