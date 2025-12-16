package Default;


	import java.util.Arrays;
	import java.util.List;
import java.util.stream.Collectors;

import org.testng.annotations.Test;

	public class Test1 {

			// TODO Auto-generated method stub
	   @Test
	public void streamCollect() {
		List<Integer> numbers=Arrays.asList(3,2,2,7,5,1,9,7);
		//numbers.stream().distinct().sorted().forEach(s->System.out.println(s));
		List<Integer> li=numbers.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li.get(2));
	}
		}

	
	