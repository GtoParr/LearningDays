package Sel;
import java.util.ArrayList; // tienes que importar el paquete para usar los arreglos
import java.util.Arrays;
import java.util.List;
public class CodeJAva2 {
	public static void main(String[] args) {
		
		// Arreglos dinamicos 
		
		//con la clase creas un objeto  a es el objeto q tiene acceso a la clase Arraylist
		//ArrayList a = new ArrayList();
		
		// Este arreglo solo puede agregar Strings
		
		ArrayList<String> a = new ArrayList<String>();
		a.add("Mangos");
		a.add("Pegas");
		a.add("Manzans");
		a.add("Cualquier cosa");
		
		// para remover valores usas 
		//a.remove(2);
		
		// llamar valores
		System.out.println(a.get(2));// intento imprimer el valor removido no se puede.
		System.out.println(a.get(3));


         for(int i =0; i < a.size();i++) {
        	 System.out.println(a.get(i));
         }
		System.out.println("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
         // otra forma es
         
         for( String val :a) {
        	 System.out.println(val);
         }
         
         // Para verificar si el item se encuentra en el arreglo, regresa True or false
         
         System.out.println(a.contains("Vaca"));
		
         //convertir un vector a un arreglo lista
         
         List<String> aa = new ArrayList<String>();
         aa.add("Rahuk");
         aa.add("vacas");
         
         
         System.out.println("***Convertir arreglo vectorial a lista****");
    	 String[] pico = {"pepe","pecas","pica","papas"};
    	 List<String> picoArrayList = Arrays.asList(pico);
         System.out.println(picoArrayList.contains("Vacanora"));
		
	}
	

}
