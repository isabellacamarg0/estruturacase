package estruturacase;
public class Bonussalario {
public static void main(String[] args) {
//Ternario	
	double salario = 2000.0;
	int anosEmpresa = 4;

	double bonus = (anosEmpresa <= 3) ? salario * 0.05 : salario * 0.07;

	System.out.println("Bônus: " + bonus);
}
}