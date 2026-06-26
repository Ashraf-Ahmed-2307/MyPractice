package com.java.basics;
import java.util.*;

public class DoWhileExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char option;

        do {
            System.out.print("Enter first number: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            int num2 = sc.nextInt();

            System.out.print("Enter operation (+,-,*,/,%): ");
            char ch = sc.next().charAt(0);

            switch (ch) {
                case '+':
                    System.out.println("Addition = " + (num1 + num2));
                    break;

                case '-':
                    System.out.println("Subtraction = " + (num1 - num2));
                    break;

                case '*':
                    System.out.println("Multiplication = " + (num1 * num2));
                    break;

                case '/':
                    if (num2 != 0)
                        System.out.println("Division = " + (num1 / num2));
                    else
                        System.out.println("Cannot divide by zero");
                    break;

                case '%':
                    if (num2 != 0)
                        System.out.println("Modulo = " + (num1 % num2));
                    else
                        System.out.println("Cannot perform modulo by zero");
                    break;

                default:
                    System.out.println("Invalid operator");
            }

            System.out.print("Do you want to perform another operation? (Y/N): ");
            option = sc.next().charAt(0);

        } while (option == 'Y' || option == 'y');

        sc.close();
    }
}
/*import java.util.*;

public class DoWhileExample {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1 = sc.nextInt();
		int num2 = sc.nextInt();
		char option;
		do {
			System.out.println("Enter operation to perform: ");
			char ch = sc.next().charAt(0);
			switch(ch) {
			case '+':{
				int res = num1+num2;
				System.out.println("The addition is "+res);
				break;
			}case '-':{
				int res = num1 - num2;
				System.out.println("The Substraction is : "+ res);
				break;
			}case '*':{
				int res = num1*num2;
				System.out.println("The multiplication is: "+ res);
				break;
			}case '/':{
				int res = num1/num2;
				System.out.println("The division is: "+ res);
				break;
			}case '%':{
				int res = num1%num2;
				System.out.println("The Modulo is: "+ res);
				break;
			}
			}
			System.out.println("do you want perform another operation:");
			option = sc.next().charAt(0);
		}while(option == 'Y' || option == 'y');
		
		sc.close();
		
	}

}*/
