package com.rc.boxunbox;

import java.io.FileInputStream;
import java.io.IOException;
public class SumofDig {

    public static void main(String[] args) throws IOException {
        String combinedFile = "C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\CombinedOutput.java";

        int sum = sumDigitsInFile(combinedFile);
        System.out.println("Sum of digits is: " + sum);
    }

    public static int sumDigitsInFile(String filePath) throws IOException {
        FileInputStream fin = new FileInputStream(filePath);
        int sum = 0;
        int x;
        while ((x = fin.read()) != -1) {
            char ch = (char) x;
            if (Character.isDigit(ch)) {
                sum += ch - '0';  // Convert char digit to int and add
            }
        }
        fin.close();
        return sum;
    }
}
