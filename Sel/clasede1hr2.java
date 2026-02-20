package Sel;

import java.util.ArrayList;

import org.testng.annotations.Test;

public class clasede1hr2 {
	public void regular2(){
		
		 ArrayList<String> names=new ArrayList<String>();
	    names.add("Paco");
		names.add("Don");
		names.add("Alekhya");
		names.add("Adam");
		names.add("Ram");
		int conunt =0;
		for (int i=0;i < names.size();i++) {
			String actual=names.get(i);
			if(actual.startsWith("A")){
				conunt++;
				
			}
			System.out.println(conunt);
		}
	 }
	 @Test
	 public void streamFilter() {
		 ArrayList<String> names=new ArrayList<String>();
		    names.add("Paco");
			names.add("Don");
			names.add("Alekhya");
			names.add("Badam");
			names.add("Ram");
			Long c=names.stream().filter(s->s.startsWith("A")).count();// evalua la expresion guardada en s
			System.out.println(c);
		
	}

}
