package utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderInput {

    public static void main(String args[]) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Your age: ");
        int age = Integer.parseInt(br.readLine().trim());

        System.out.print("Enter Your Full Name: ");
        String name = br.readLine();

        System.out.print("Enter your GPA: ");
        double gpa = Double.parseDouble(br.readLine().trim());

        System.out.print("Enter your grade (A/B/C): ");
        char grade = br.readLine().charAt(0);

        System.out.println("Age: "+age+", Name: "+name+", GPA: "+gpa+", Grade: "+grade);

        // comma-separated inputs
        System.out.print("Enter age, name, GPA, and grade separated by commas: ");
        String[] parts = br.readLine().split(",");
        int age2 = Integer.parseInt(parts[0].trim());
        String name2 = parts[1].trim();
        double gpa2 = Double.parseDouble(parts[2].trim());
        char grade2 = parts[3].trim().charAt(0);
        System.out.println("Age: "+age2+", Name: "+name2+", GPA: "+gpa2+", Grade: "+grade2);

        // space-separated inputs
        System.out.print("Enter age, name, GPA, and grade separated by spaces: ");
        String[] parts2 = br.readLine().trim().split("\\s+");
        int age3 = Integer.parseInt(parts2[0].trim());
        String name3 = parts2[1].trim();
        double gpa3 = Double.parseDouble(parts2[2].trim());
        char grade3 = parts2[3].trim().charAt(0);
        System.out.println("Age: "+age3+", Name: "+name3+", GPA: "+gpa3+", Grade: "+grade3);

        // Fixed number of comma-separated inputs lines (N test cases / records)
        int n = Integer.parseInt(br.readLine().trim());
        while(n > 0){
            String[] parts4 = br.readLine().trim().split("\\s+");
            int age4 = Integer.parseInt(parts4[0].trim());
            String name4 = parts4[1].trim();
            double gpa4 = Double.parseDouble(parts4[2].trim());
            char grade4 = parts4[3].trim().charAt(0);
            System.out.println("Age: "+age4+", Name: "+name4+", GPA: "+gpa4+", Grade: "+grade4);
            n--;
        }

        //Unknown number of comma-separated inputs lines (Until blank line or End-Of-File)
        String line;
        while((line = br.readLine()) != null && !line.trim().isEmpty()){
            String[] parts4 = br.readLine().trim().split("\\s+");
            int age4 = Integer.parseInt(parts4[0].trim());
            String name4 = parts4[1].trim();
            double gpa4 = Double.parseDouble(parts4[2].trim());
            char grade4 = parts4[3].trim().charAt(0);
            System.out.println("Age: "+age4+", Name: "+name4+", GPA: "+gpa4+", Grade: "+grade4);
        }

        br.close();

    }
}
