package Main;

public class Operador {
    public static void main(String[] args) {
        int num1 = 3;
        int num2 = 7;


        String Num1 = "" + num1;
        String Num2 = "" + num2;


        System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
        System.out.println(Num1 + " + " + Num2 + " = " + (Num1 + Num2));
        System.out.println(num1 + " ^ " + num2 + " = " + (num1^num2));
        System.out.println(num1 + " % " + num2 + " = " + (num1%num2));
        System.out.println(num1 + " < " + num2 + " = " + (num1<num2));
        System.out.println(num1 + " > " + num2 + " = " + (num1>num2));
        System.out.println(num1 + " <= " + num2 + " = " + (num1<=num2));
        System.out.println(num1 + " >= " + num2 + " = " + (num1>=num2));
        System.out.println(num1 + " == " + num2 + " = " + (num1==num2));
        System.out.println(num1 + " ! " + num2 + " = " + (num1!=num2));

    }
}
