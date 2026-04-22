package estruturacase;
import java.util.Scanner;
public class AnoBissexto {
public static void main(String[] args) {
   Scanner sc = new Scanner(System.in);
   System.out.print("Digite um ano: ");
       int ano = sc.nextInt();
   String resultado = ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
       ? "Ano bissexto"
       : "Não é bissexto";
   System.out.println(resultado);
   sc.close();
    }
}