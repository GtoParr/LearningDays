package Sel;

public class Examen1 {

 public static void main( String[] args) {
	 
	 // crea un arreglo 
	 int[] numbers = {1,2,3,4,5};
	 
	 // imprime el primer y el ultimo numero 
	 System.out.println("Primer numero " + numbers[0]);
	 System.out.println("Ultimo numero " + numbers [numbers.length - 1]);
	 
	 
	 // Imrprime los numeros en orden contrario
	 System.out.println("Numeros en order inverso ");
	 
	 for(int i = numbers.length -1; i >= 0; i--) {
		 
		 System.out.println(numbers[i]);
		 
	 }
	 
	 // imprime el tama;o del vector 
	 
	 System.out.println("Tama;o del vector " + numbers.length);

	 
	 
 }
}
