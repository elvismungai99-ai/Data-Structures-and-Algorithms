package com.elvis.java.learning.projects;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class SwitchCompiler {
    static class Case {
        String action;
        String label;
        boolean hasBreak;

        Case(String label, String action, boolean hasBreak) {
            this.label = label;
            this.action = action;
            this.hasBreak = hasBreak;
        }

        record CaseEntry(String label, String action, boolean hasBreak) {
            boolean isDefault() {
                return label.equalsIgnoreCase("default");
            }

        }

        public static void simulateSwitch(String value,List<CaseEntry>cases) {
            int entryIndex=-1;

            for(int i=0; i< cases.size();i++){
                CaseEntry c=cases.get(i);
                if(!c.isDefault()&& c.label().equals(value)){
                    entryIndex=i;
                    break;
                }
            }

            if(entryIndex==-1){
                for(int i=0; i< cases.size();i++){
                    if(cases.get(i).isDefault()){
                        entryIndex=i;
                        break;
                    }
                }
            }
            if(entryIndex==-1){
                System.out.println("nonoutput and no default");
                return;
            }
            System.out.println("output");
            for(int i=entryIndex; i< cases.size();i++){
                CaseEntry c=cases.get(i);
                System.out.println(" "+c.action());
                if(c.hasBreak())break;
            }
        }
        public static void main(String[]args){
            Scanner sc=new Scanner(System.in);
            List<CaseEntry>cases=new ArrayList<>();
            System.out.println("Enter switch value");
            String value= sc.nextLine().trim();
            System.out.println("how many cases(including default cases)");
            int n=Integer.parseInt(sc.nextLine().trim());
            for(int i=0; i<n; i++){
                System.out.println("case"+(i+1)+" ");
                System.out.println("label (or default):");
                String Label= sc.nextLine().trim();

                System.out.println("Action string");
                String action=sc.nextLine().trim();

                System.out.println("has break(yes/no):");
                boolean hasBreak=sc.nextLine().trim().equalsIgnoreCase("yes");
                cases.add(new CaseEntry(Label,action,hasBreak));
            }
            System.out.println("simulation switch(" +value +")");
            simulateSwitch(value,cases);
        }
    }
}
