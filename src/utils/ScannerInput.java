package utils;

import java.util.Scanner;
public class ScannerInput {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Your Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your GPA: ");
        double gpa = Double.parseDouble(sc.nextLine());

        System.out.print("Enter your grade (A/B/C): ");
        char grade = sc.nextLine().charAt(0);

        System.out.println("Age: "+age+", Name: "+name+", GPA: "+gpa+", Grade: "+grade);

        // comma-separated inputs
        System.out.print("Enter age, name, GPA, and grade separated by commas: ");
        String[] parts = sc.nextLine().split(",");
        int age2 = Integer.parseInt(parts[0].trim());
        String name2 = parts[1].trim();
        double gpa2 = Double.parseDouble(parts[2].trim());
        char grade2 = parts[3].trim().charAt(0);
        System.out.println("Age: "+age2+", Name: "+name2+", GPA: "+gpa2+", Grade: "+grade2);

        // space-separated inputs
        System.out.print("Enter age, name, GPA, and grade separated by spaces: ");
        String[] parts2 = sc.nextLine().trim().split("\\s+");
        int age3 = Integer.parseInt(parts2[0].trim());
        String name3 = parts2[1].trim();
        double gpa3 = Double.parseDouble(parts2[2].trim());
        char grade3 = parts2[3].trim().charAt(0);
        System.out.println("Age: "+age3+", Name: "+name3+", GPA: "+gpa3+", Grade: "+grade3);

        sc.close();

    }
}
