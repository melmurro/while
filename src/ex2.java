void main (){
    Scanner sc = new Scanner(System.in);

    int num1 = 3;

    int num2 = 0;

    while (num1 != num2){

        IO.println("digite um numero");

        num1 = sc.nextInt();

        if (num1%2==0) {

            IO.println("Par");

        }else {

            IO.println("impar");



        }
    }

//    IO.println(40%2==0);
}