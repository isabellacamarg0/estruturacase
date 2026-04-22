package estruturacase;
import java.io.PrintStream;
import java.util.Scanner;
public class Bonussalario {
public static void main(String[] args) {

//TENÁRIO	
	Scanner ler = new Scanner (System.in);
	//
	double salario = 1.500;

	System.out.print("Digite quantos anos você tem na empresa: ");
	int anos = ler.nextInt();

	double bonus = (anos <= 3) ? salario * 0.05 : salario * 0.07;

	System.out.println("Bônus: " + bonus);

	ler.close();
	   }
	}
