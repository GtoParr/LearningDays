package Sel;

public class CodeJAva1 {
	
	public static void main(String[] args) {
	
	int myNumber = 5;                      // enteros
	String website = "  Rahul Shetty Acadmy"; // lettras
	char letter = 'r';	
	double dec = 5.99;
	boolean myCard = true;
	
	
	System.out.println(myNumber);//muestra en la consola
	System.out.println(myNumber+" Son las cosas de la vida");// con el + juntas variables con strings
	System.out.println(myNumber+website);
	
	//arrays
	int[] arr = new int [5];
	arr[0]=1;
	arr[1]=2;
	arr[2]=3;
	arr[3]=4;
	arr[4]=5;
	
	int[] arr2 = {1,2,3,4,51,123,23,4,5,6,7,34,5,6,4,};
	System.out.println(arr2[2]);
	
	//for loop
	// Ejemplo: Imprimir un mensaje 5 veces
	for (int i = 0; i < arr.length; i++) {
	    System.out.println("Iteración número: " + i);
	    System.out.println(arr[i]);
	}

	
	for (int i = 0; i < arr2.length; i++) {
		System.out.println(arr2[i]);
	}
	String[] name = {"blanco", "Negro", "rojo"};
	
	for (int i = 0; i < name.length; i++) {
		System.out.println(name[i]);
	}  
	
	for(String s: name) {         // si creas una variable s y pones la variable del arreglo solo busca el ta;o del for y el incremoto es de 1 en 1
		System.out.println(s);
	}
	// imprimir solo los multiplos de 2: 2,4,6,8,10,122.
	for (int i=0;i< arr2.length;i++) {
		
		if (arr2[i] % 2 == 0){
			System.out.println(arr2[i] + "It is multiple of 2");
		}
		else {
			System.out.println(arr2[i]+"is not multiple of 2");
		}
		
          
	}
	
	
	
	
	
	
	
	}
	
	

}
