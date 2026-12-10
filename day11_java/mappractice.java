package day11_java;
import java.util.*;
public class mappractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<Integer, String> map = new HashMap<Integer, String>();       
     
	      map.put(100, "Andrew");    
	      map.put(101, "Tom");    
	      map.put(99, "Jack");        
	      System.out.println(map);  
	
	      map.put(100, "David");    
	      map.put(101, "Robert");    
	      map.put(99, "Emma");     
	      System.out.println(map);  
	      map.put(102, "Noah");
	      System.out.println("After updation: ");  
	      System.out.println(map);  
     
	      map.put(100, "Oliver");    
	      map.put(101, "Theodore");    
	      map.put(99, "Mary");   
	      System.out.println(map);  
	      map.remove(100);   
	      System.out.println("After removing key 100 and its mapping: ");  
	      System.out.println(map);  
	      
	map.put(100, "Smith");    
        map.put(101, "Williams");    
        map.put(102, "Johnson");       
        map.entrySet()     
            .stream() 
            .sorted(Map.Entry.comparingByKey())     
            .forEach(System.out::println);
	
	
		map.put(100, "Garcia");    
	    map.put(101, "Williams");    
	    map.put(102, "Liam");    
	  // Returns a Set view of the mappings contained in this map    
	  map.entrySet() // Returns a Set view of the mappings contained in this map    
	        .stream() // Returns a sequential Stream with this collection as its source    
	      .sorted(Map.Entry.comparingByKey(Comparator.reverseOrder())) // Sorted according to the provided Comparator    
	      .forEach(System.out::println);
		
		
		
	}

}
