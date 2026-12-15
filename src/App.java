import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        Calculator calculator = new Calculator();

        String number1,
               number2,
               operation;

        //Asking for number 1
        System.out.println("Number 1:");
        number1 = in.nextLine();

        //Asking for number 2
        System.out.println("Number 2:");
        number2 = in.nextLine();

        //Asking for operator
        System.out.println("Operation: (+, -, *, /)");
        operation = in.nextLine();

        //Converting String into double
        double num1 = Double.parseDouble(number1);
        double num2 = Double.parseDouble(number2);

        //Outputting result
        if(operation.equals("+")){
            System.out.println("Addition result: " + calculator.addition(num1, num2));
        } else if(operation.equals("-")){
            System.out.println("Subtraction result: " + calculator.subtraction(num1, num2));
        }
        else if(operation.equals("*")){
            System.out.println("Multiplication result: " + calculator.multiplication(num1, num2));
        }
        else if(operation.equals("/")){
            System.out.println("Division result: " + calculator.division(num1, num2));
        }
    }
}
class Calculator{

    double addition(double num1, double num2){
        return num1 + num2;
    }
    
    double subtraction(double num1, double num2){
        return num1 - num2;
    }

    double multiplication(double num1, double num2){
        return num1 * num2;
    }
    double division(double num1, double num2){
        return num1 / num2;
    }
}
