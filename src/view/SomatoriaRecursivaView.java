package view;

import controller.SomatoriaRecursivaController;

public class SomatoriaRecursivaView {

	public static void main(String[] args) {
		int num = 5;
		SomatoriaRecursivaController somatoriaRecursiva = new SomatoriaRecursivaController();
		System.out.println(somatoriaRecursiva.calcularSomatoria(num));
	}
}