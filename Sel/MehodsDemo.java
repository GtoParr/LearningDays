package Sel;

public class MehodsDemo {
	public static void main(String[] args) {

		MehodsDemo d = new MehodsDemo(); // Esto tiene que esta referido al Public class
		String name = d.getData();
		System.out.println(name);
		MethodDemo2 d1 = new MethodDemo2();
		d1.getUserData();

	}

	public String getData() { // Declarar el metodo publico void, quiere decir que no tiene nada, limpio.

		System.out.println("Hola a todos desde aqui pa alla");
		return "Pepe pecas";
	}

	public static String getData2() {
		System.out.println("Desde el get data2");
		return "Pepe pecas";
	}

}
