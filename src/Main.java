import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double n1, n2, resultfinal;
        char operacao;
        Scanner log = new Scanner(System.in);
        System.out.println("isso é uma calculadora digite o primeiro numero");
        n1 = log.nextDouble();
        System.out.println("digite o proximo numero");
        n2 = log.nextDouble();
        System.out.println("o que você quer fazer fazer com esse numero");
               System.out.println("pra samar digite +");
               System.out.println("para subitrair digite -");
               System.out.println("pra multiplicar digite *");
               System.out.println ("para dividir digite / ");
        //forma de usar o next char no scanner descoberta a baixo
         operacao = log.next().charAt(0);
         switch (operacao) {
             case '+':
                 resultfinal = n1+n2;
                 break;
             case '-':
                 resultfinal =n1-n2;
                 break;
             case '*':
             resultfinal =n1*n2;
                break;
             case '/':
                 resultfinal =n1/n2;
                 break;
             default:
                 System.out.println("opição não selecionavel");
                 return;
         }
        System.out.println(resultfinal);
    }
}