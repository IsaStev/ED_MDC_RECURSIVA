package view;
import controller.MdcController;
//CALCULA MDC
public class MdcView {

	public static void main(String[] args) {
		
		MdcController mdc = new MdcController();
		
		int x = 20;
		int y = 24;
		
		int resultado = mdc.calculaMDC(x, y);
		
		System.out.println("O MDC de " + x + " e " + y + " é " + resultado);
	}
}