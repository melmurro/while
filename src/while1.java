import java.util.Scanner;
public class while1 {

    static void main() {

        Scanner sc = new Scanner(System.in);

        int num1 = 0;

        //roda se a condição for verdadeira

        while (num1 != 1) {
            IO.println("Digite o numero secreto");
            num1 = sc.nextInt();

        }
    }
}