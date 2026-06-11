package com.elvis.java.learning.projects;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;


public class ValidationFramework {
    private final Scanner scanner = new Scanner(System.in);

    public Scanner getScanner() {
        return scanner;
    }

    enum ValidationRule {
        INT_RANGE,
        DATE_FORMAT_RULES,
        YES_NO
    }

    public List<String> validate(String fieldName, String inputString, ValidationRule ruleType) {
        List<String> errorList = new ArrayList<>();
        if(inputString==null|| inputString.trim().isEmpty()){
            errorList.add(fieldName + "cannot be empty");
            return errorList;
        }
        switch (ruleType) {
            case INT_RANGE:
                try {
                    int value = Integer.parseInt(inputString);
                    if (value < 1 || value > 100) errorList.add("value out of range(1 - 100) ");

                } catch (NumberFormatException e) {
                    errorList.add("invalid format. please enter a number");
                }
                break;
            case DATE_FORMAT_RULES:
                try {
                    LocalDate.parse(inputString, DateTimeFormatter.ISO_LOCAL_DATE);
                } catch (DateTimeParseException e) {
                    errorList.add("invalid date formatter. please enter date as YYYY-MM-DD");
                }
                break;
            case YES_NO:
                if (!inputString.equalsIgnoreCase("yes") && !inputString.equalsIgnoreCase("no")) {
                    errorList.add("invalid choice. please input yes or no");
                }
                break;
//            default:
//                System.err.println("unknown validation type-" + ruleType);
        }

        return errorList;
    }

    public Object parse(String inputString, String ruleType) {
//        if (inputString.equalsIgnoreCase("CANCEL")) {
//            return "CANCEL";
//        }
        switch (ruleType) {
            case "INT_RANGE":
                return Integer.parseInt(inputString);

            case "DATE_FORMAT_RULES":
                return LocalDate.parse(inputString, DateTimeFormatter.ISO_LOCAL_DATE);

            case "YES_NO":
                return inputString.equalsIgnoreCase("yes");

            default:
                return inputString;
        }
    }

    public static void main(String[] args) {


        Scanner menuScanner = new Scanner(System.in);
        boolean exitProgram = false;

        while (!exitProgram) {
            System.out.println("\n main menu");
            System.out.println("1.Enter data");
            System.out.println("2.exit");
            System.out.println("choice");

            String choice = menuScanner.nextLine();

            if ("1".equals(choice)) {
                runDataEntryForm();
            } else if ("2".equals(choice)) {
                exitProgram = true;
            } else {
                System.out.println("invalid choice. Please enter 1 or 2 ");
            }
        }
//        runDataEntryForm();
        System.out.println("program exited ");
    }


    public static void runDataEntryForm() {

        ValidationFramework validator = new ValidationFramework();
        Scanner scanner = new Scanner(System.in);

        boolean formValid = false;
        while (!formValid) {

            System.out.println("\n...data EntryForm");
            System.out.println("Cancellability anytime to return to main menu");

            System.out.println("enter age (1-100): ");
            String ageInput = scanner.nextLine();
            if (ageInput.equalsIgnoreCase("cancel")) return;

            System.out.println("enter date(YYYY-MM-DD): ");
            String dateInput = scanner.nextLine();
            if (dateInput.equalsIgnoreCase("cancel")) return;

            System.out.println("confirm entry(yes/no): ");
            String confirmInput = scanner.nextLine();
            if (confirmInput.equalsIgnoreCase("cancel")) return;

            List<String> allErrors = new ArrayList<>();

            allErrors.addAll(validator.validate("Age", ageInput, ValidationRule.INT_RANGE));
            allErrors.addAll(validator.validate("date", dateInput, ValidationRule.DATE_FORMAT_RULES));
            allErrors.addAll(validator.validate("confirm", confirmInput, ValidationRule.YES_NO));

            int age = 0;
            LocalDate eventDate = null;
            boolean confirm = false;
            if (!allErrors.isEmpty()) {
                System.out.println("\nValidation Error");

                for (String error : allErrors) {
                    System.out.println("-" + error);
                }
                System.out.println("\n please re enter the form");
            } else {
                age = (int) validator.parse(ageInput, String.valueOf(ValidationRule.INT_RANGE));
                eventDate = (LocalDate) validator.parse(dateInput, String.valueOf(ValidationRule.DATE_FORMAT_RULES));
                confirm = (boolean) validator.parse(confirmInput, String.valueOf(ValidationRule.YES_NO));

            }

            System.out.println("\n data successfully collected");
            System.out.println("Age:" + age);
            System.out.println("Event date:" + eventDate);
            System.out.println("confirmation:" + confirm);

            formValid=true;


        }
    }
}
