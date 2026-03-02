package controller;
//CALCULA MDC
public class MdcController {
	
	public MdcController(){
		super();
	}
	
	public int calculaMDC (int x, int y) {
		//CASO BASE
		if( x == y) {
			return x;
		}
		//SE X > Y, SUBTRAIMOS Y DE X E CHAMAMOS A FUNÇÃO NOVAMENTE
		else if (x > y) {
			return calculaMDC(x - y, y);
		}
		//SE X < Y INVERTE A POSIÇÃO PRA VOLTAR NA PRIMEIRA CHAMADA
		else {
			return calculaMDC(y,x);
		}
	}
}