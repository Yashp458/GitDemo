import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.annotations.Test;

public class NewStream {

	@Test
	public  void regular() {
		// TODO Auto-generated method stub
		
		ArrayList<String>names= new ArrayList<String>();
		
		names.add("Abhi");
		names.add("Don");
		names.add("Adam");
		names.add("Alekya");
		names.add("Ram");
		
		int count=0;
		
		for(int i=0;i<names.size();i++)
		{
			if(names.get(i).startsWith("A"))
			{
				System.out.println(names.get(i));
				count++;
			}
		}
		System.out.println(count);
		
		
		System.out.println("=========================");
		
		System.out.println(names.stream().filter(s->s.startsWith("R")).count());
	}
	
	@Test
	public void test2()
	{
		Stream.of("Abhijeet","Don","Adam","Alekya","Ram").filter(s->s.startsWith("A")).filter(s->s.length()>4).forEach(s->System.out.println(s));
		//System.out.println("Count is "+count);
		System.out.println(Stream.of("Abhijeet","Don","Adam","Alekya","Ram","ajay").filter(s->s.startsWith("a")).
				map(s->s.equalsIgnoreCase("A")).count());
	}
	
	@Test
	public void test3()
	{
		Stream.of("Abhijeet","Don","Adam","Alekya","Ram").filter(s->s.startsWith("A")).map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		
		List<String> names=Arrays.asList("Abhijeet","Don","Adam","Alekya","Ram");
		
		System.out.println("==========================================**************************");
		names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase()).forEach(s->System.out.println(s));
		Stream<String>updatedNames=names.stream().filter(s->s.startsWith("A")).sorted().map(s->s.toUpperCase());
		
	}
	
	@Test
	public void collect()
	{
		Stream<String>names=Stream.of("Raj","Abhi","Power","Vikram").sorted();
		List<String>ls=names.collect(Collectors.toList());
		for(int i=0;i<ls.size();i++)
		{	
			System.out.println("=================="+ls.get(i));
		}	
	}
	

}	




