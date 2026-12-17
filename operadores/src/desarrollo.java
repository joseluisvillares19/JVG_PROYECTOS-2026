import java.util.Scanner;


public class desarrollo {


    public static void main (String[] args){
        //Arimeticos

        int operando1=10;
        int operando2 =5;
        operando1++;
        operando1++;
        operando1++; //13
        operando2--;
        operando2--;
        operando2--; //2
        operando2--; //1
        int suma=operando1+operando2;//14
        int resta=operando1-operando2;//12
        int multiplicacion= operando1*operando2;//13
        double division= (double) operando1 / operando2;//13.0
        int resto= operando1%operando2 ; // 0
        System.out.println("Proyecto operadores");
        Scanner lector=new Scanner(System.in);
        System.out.println("introduce tu nombre");
        String nombre=lector.nextLine();
        System.out.println("introduce el ciclo en que estas matriculado");
        String ciclo=lector.nextLine();
        System.out.println("que nota crees que sacaré a final del curso");
        int nota=lector.nextInt();
        System.out.println("nombre: "+nombre);
        System.out.println("ciclo: "+ciclo);
        System.out.println("nota:"+nota);
        System.out.println("la resta " +resta);
        System.out.println("la suma " + suma);
        System.out.println("la multiplicacion " +multiplicacion);
        System.out.println("la divison " +division);
        System.out.println("el resto " + resto);

        operando1=10;
        operando2=7;
        System.out.println("la suma de los operandos es " + (operando1+operando2));
        String op1="5";//int
        String op2="15";//int
        System.out.println("la suma de los str es "  +(Integer.parseInt (op1)+ Integer.parseInt(op2)));

        //asignacion ->dar un valor
        operando1=20;
        operando2=10;
        operando1 +=14;// operando1=operando1+14;34
        operando1-=4;//30
        operando1*=2;//60
        operando1/=10;//6
        operando1*=operando2;//60
        operando1 %=2;//0

        //relacionales (comparación) -- (siempre obtengo un bolean) > >= < <= == !=
        operando1 = 10;
        operando2 = 15;
        boolean comparacion = operando1>10; //false
        System.out.println("el resultado de la comparacion de > es " +comparacion);
        comparacion=operando1>=10;// true
        System.out.println("el resultado de la comparacion de >= es "+ comparacion);
        comparacion=operando2<operando1;//false
        System.out.println("el resultado de la comparacion de < es" + comparacion );
        comparacion=operando2==operando1;//false
        System.out.println("el resultado de la comparacion de == es"+ comparacion);

      //logicos-- AND & OR|| (siempre obtengo un boolean)
        // Sueldo más de 40000 y edad menor de 20
        // sueldo más de 40000 y edad más de 20 y menor de 30
        operando1=30;
        operando2=20;
        boolean resuladologico= operando1<10 && operando2*2>30;//false
        resuladologico=operando1<10 || operando2*2>30;//true
        System.out.println();







    }
}




