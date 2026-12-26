package StreamApIOperations;

import java.util.List;
import java.util.stream.Collectors;

public class Collectorstolist {
	
    public static void main(String[] args)
    {
    	List<String> names = List.of("arjun","abhimanyu","Ajinkya","porus","puru");
    	
         List<String> update = names.stream()
        .filter((i)->(i.startsWith("a")))
        .collect(Collectors.toList());//terminal operation
        
        
    	
       System.out.println(update);
    }

}
