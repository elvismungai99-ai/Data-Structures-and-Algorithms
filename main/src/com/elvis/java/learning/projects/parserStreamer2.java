package com.elvis.java.learning.projects;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Scanner;
import java.util.Stack;

public class parserStreamer2 {
    public static int evaluateStream(Reader reader) throws IOException {
        Stack<Integer> valueStack = new Stack<>();
        Stack<Character> operatorStack = new Stack<>();
        int position = 0;
        int currentNumber = 0;
        boolean expectOperand = true;
        boolean buildingNumber = false;
        int ch;
        while ((ch = reader.read()) != -1) {
            position++;
            char C = (char) ch;
            if (Character.isWhitespace(C)) {
                continue;
            }

            if (Character.isDigit(C)) {
                if(!buildingNumber && !expectOperand){

                    while (!operatorStack.isEmpty() && precedence(operatorStack.peek()) >= precedence('*')) {
                        applyTopOperator(valueStack, operatorStack, position);
                    }
                    operatorStack.push('*');
                    expectOperand=true;
                }
                buildingNumber = true;
                currentNumber = currentNumber * 10 + (C-'0');
                expectOperand = false;
                continue;
            }

            if (buildingNumber) {
                valueStack.push(currentNumber);
                currentNumber = 0;
                buildingNumber = false;
            }

            if (C == '+' || C == '-' || C == '*' || C == '/') {
                if (expectOperand) {
                    throw new RuntimeException("missing operand@position" + position);
                }

                while (!operatorStack.isEmpty() && precedence(operatorStack.peek()) >= precedence(C)) {
                    applyTopOperator(valueStack, operatorStack, position);
                }
                operatorStack.push(C);
                expectOperand = true;
                continue;
            }
            if (C == '(') {
                if(!expectOperand){

                    while (!operatorStack.isEmpty() && precedence(operatorStack.peek()) >= precedence('*')) {
                        applyTopOperator(valueStack, operatorStack, position);
                    }
                    operatorStack.push('*');
                }
                operatorStack.push(C);
                expectOperand = true;
                continue;
            }

            if (C == ')') {
                if (expectOperand) {
                    throw new RuntimeException("missing matching () @position" + position);
                }
                while (!operatorStack.isEmpty() && operatorStack.peek() != '(') {
                    applyTopOperator(valueStack, operatorStack, position);
                }
                if (operatorStack.isEmpty()) {
                    throw new RuntimeException("unmatched () @ position" + position);
                }
                operatorStack.pop();
                continue;
            }

            throw new RuntimeException("unexpected character" + C + position);
        }
                if (buildingNumber) {
                    valueStack.push(currentNumber);
                }

                if (expectOperand) {
                    throw new RuntimeException("expression ends unexpectedly");
                }

                while (!operatorStack.isEmpty()) {
                    if (operatorStack.peek() == '(') {
                        throw new RuntimeException("unmatched '(' @position");
                    }
                    applyTopOperator(valueStack, operatorStack, position);
                }

                if (valueStack.size() != 1) {
                    throw new RuntimeException("invalid expression");
                }
                return valueStack.pop();

        }

    private static void applyTopOperator(Stack<Integer> valueStack, Stack<Character> operatorStack, int position) {

        int right = valueStack.pop();
        int left = valueStack.pop();
        char op = operatorStack.pop();
        int result;
        switch (op) {
            case '+'->
                result = left + right;

            case '-'->
                result = left - right;

            case '*'->
                result = left * right;

            case '/'->{
                if (right == 0) {
                    throw new RuntimeException("divide by 0 @ position");
                } else{
                    result = left / right;

                }
            }



            default->{
                throw new RuntimeException("invalid operator");
            }
        }
        valueStack.push(result);
    }

    private static int precedence(char C) {
        if (C == '+' || C == '-') return 1;
        if (C == '*' || C == '/') return 2;
        return 0;
    }

    public static void main(String[] args) throws Exception {
        System.out.println("enter your expression");
        Scanner scanner=new Scanner(System.in);
        String expression = scanner.nextLine();
        System.out.println("Result= " + evaluateStream(new StringReader(expression)));
    }
}



