package com.example.calculator;

import java.util.Scanner;

public class App 
{
    public static void main(String[] args)
    {
        Calculator calc = new Calculator();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        System.out.println("Choose operation (+, -, *, /):");
        char op = sc.next().charAt(0);

        int result;

        switch (op) {
            case '+':
                result = calc.add(a, b);
                break;
            case '-':
                result = calc.sub(a, b);
                break;
            case '*':
                result = calc.mul(a, b);
                break;
            case '/':
                result = calc.div(a, b);
                break;
            default:
                System.out.println("Invalid operation");
                return;
        }

        System.out.println("Result: " + result);
    }
}