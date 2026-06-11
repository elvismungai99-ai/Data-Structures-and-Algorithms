package com.elvis.java.learning.projects;

import java.util.*;

public class MiniLanguageInterpreter {
    private final Map<String, Integer> variables = new HashMap<>();//Map to store variables and their values

    private final Map<String, Integer> labels = new HashMap<>();//Map to store label names and their values

    private static final List<String> program = new ArrayList<>();//List storing program instructions

    private final Set<String> visitedSites = new HashSet<>();//Set to detect the infinite loops

    private int pc = 0;//program counter

    private static final int MAX_VARIABLES = 10;//maximum umber of variables required

    //method load program: loads program instructions to the memory
    public void loadProgram(List<String> instructions) {
        program.addAll(instructions);
        indexLabels();
    }

    //method index labels: scans program and records where labels appear
    //allows jumping of labels even if they appear later
    private void indexLabels() {

        for (int i = 0; i < program.size(); i++) {
            String line = program.get(i).trim();
            String[] parts = line.split(" ");

            if (parts[0].equals("label")) {
                labels.put(parts[1], i);
            }
        }
    }

    //method run: executes the program instruction by instruction
    public void run() {
        while (pc < program.size()) {
            detectInfiniteLoop();
            String line = program.get(pc).trim();
            execute(line);
        }
    }

    //method detect infinite loop: checks if the same state repeats
    private void detectInfiniteLoop() {
        String state = pc + variables.toString();

        if (visitedSites.contains(state)) {
            throw new RuntimeException("infinite loop detected");
        }
        visitedSites.add(state);
    }

    //method execute: determines which instruction to execute
    private void execute(String instructions) {
        String[] parts = instructions.split(" ");
        switch (parts[0]) {
            case "set":
                setVariable(parts[1], Integer.parseInt(parts[2]));
                pc++;
                break;

            case "add":
                addVariable(parts[1], Integer.parseInt(parts[2]));
                pc++;
                break;

            case "sub":
                subVariables(parts[1], Integer.parseInt(parts[2]));
                pc++;
                break;

            case "div":
                divVariables(parts[1], Integer.parseInt(parts[2]));
                pc++;
                break;

            case "print":
                printVariables(parts[1]);
                pc++;
                break;

            case "goto":
                jumpToLabel(parts[1]);
                pc++;
                break;

            case "if":
                conditionalJump(parts);
                break;

            case "label":
                pc++;
                break;

            case "stop":
                System.out.println("program stopped");
                pc = program.size();
                break;

            default:
                throw new RuntimeException("unknown command: " + parts[0]);

        }

    }


    //method setVariable: set a variable to a specific value
    private void setVariable(String var, int value) {

        checkVariableLimit();
        variables.put(var, value);
    }

    //method add variable: it adds a value to a variable
    private void addVariable(String var, int value) {
        int current = variables.getOrDefault(var, 0);
        variables.put(var, current + value);
    }

    //method subtract variable: it subtracts a value from a variable
    private void subVariables(String var, int value) {
        int current = variables.getOrDefault(var, 0);
        variables.put(var, current - value);
    }

    //method divide variables: divides a variable by a value and checks division by zero
    private void divVariables(String var, int value) {
        if (value == 0) {
            throw new ArithmeticException("not divisible by zero");
        }
        int current = variables.getOrDefault(var, 0);
        variables.put(var, current / value);
    }

    //method print variables: prints value of a variable
    private void printVariables(String var) {
        int value = variables.getOrDefault(var, 0);
        System.out.println(var + "=" + value);
    }

    //method jump to label: moves program counter to a label
    private void jumpToLabel(String label) {
        if (!labels.containsKey(label)) {
            throw new RuntimeException("undefined label: " + label);
        }
        pc = labels.get(label);
    }

    //method condition jump: executes if condition and jumps if it is true
    private void conditionalJump(String[] parts) {
        String var = parts[1];
        String operator = parts[2];
        int value = Integer.parseInt(parts[3]);
        String label = parts[5];

        int varValue = variables.getOrDefault(var, 0);
        boolean condition = false;

        switch (operator) {
            case ">":
                condition = varValue > value;
                break;

            case "<":
                condition = varValue < value;
                break;

            case "==":
                condition = varValue == value;
                break;

            case "!":
                condition = varValue != value;
                break;
        }
        if (condition) {
            jumpToLabel(label);
        } else {
            pc++;
        }
    }

    //method check variable: makes sure we do not exceed the maximum variable limit
    private void checkVariableLimit() {
        if (variables.size() >= MAX_VARIABLES) {
            throw new RuntimeException("maximum variable limit reached");
        }
    }

    //the main method
    public static void main(String[] args) {
        MiniLanguageInterpreter interpreter = new MiniLanguageInterpreter();
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter your program instructions");
        System.out.println("type 'run' when finished.\n");

        while (true) {
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("run")) {
                break;
            }
            program.add(line);
        }
//        List<String> program= Arrays.asList(
//                "set x 5",
//                "label loop",
//                "print x",
//                "sub x 1",
//                "if x > 0 goto loop",
//                "stop"
//        );
//
        interpreter.loadProgram(program);
        interpreter.run();
    }
}
