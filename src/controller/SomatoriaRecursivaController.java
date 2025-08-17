package controller;

public class SomatoriaRecursivaController {

	public SomatoriaRecursivaController() {
		super();
	}

	public double calcularSomatoria(int num) {
		if (num == 1) {// qd num for 1, o resultado é 1
			return 1;
		} else {
			return ((double) 1 / (double) num) + calcularSomatoria(num - 1);// faz a conta da somatoria dividindo 1 pelo
																			// num atual e chama a funcao decrementando
																			// 1 de num
		}
	}
}