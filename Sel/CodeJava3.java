package Sel;

public class CodeJava3 {

	public static void main(String[] args) {
		String s = "Gilberto PArra";
		String s1 ="Rahul Shetty Academy";
		
		
		// new memory allocate operator
		
		String s2 = new String("WelcomeHome");
		
		//Break this string 3 sections
		
		String ss = ("Rahul Shetty Academy");
		String[] splitterString = ss.split(" "); //Dividir la varible ss en 3, 1 por cada espacio. 
		System.out.println(splitterString[0]);
		System.out.println(splitterString[1]);
		System.out.println(splitterString[2]);
		System.out.println("***Imorime solo la palabra de enmedio *****");
        System.out.println(splitterString[1].trim());
        
        System.out.println("xxxxx Imprime caracter por caracter");
        for(int i=0;i<ss.length();i ++) {
        	System.out.println(ss.charAt(i));
        }
		
        System.out.println("*****Print in reveser");
        for(int i= ss.length() -1 ; i >0; i--) {
            System.out.println(ss.charAt(i));

        }
	}
}
