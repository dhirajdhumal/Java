package Practice.PreDefineInterface.Supplier;

import java.time.LocalDate;
import java.util.Date;
import java.util.function.Supplier;

public class ReturnLocalDate {	
	public static void main(String[] args) {
		Supplier<LocalDate> d = ()->{
			return LocalDate.now();
		};
		
		LocalDate date = d.get();
		System.out.println(date);
	}
}
