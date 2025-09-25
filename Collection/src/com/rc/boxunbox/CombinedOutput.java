package com.rc.boxunbox;
import java.io.FileInputStream;
import java.io.IOException;
public class vowels {
    public static void main(String[] args) throws IOException {
        System.out.println("\nVowel counts in the file:");
        // Re-open the file to count vowels
        FileInputStream fin = new FileInputStream("C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\Unboxing.java");
        countVowels(fin);
        fin.close();
    }
    public static void countVowels(FileInputStream fin) throws IOException {
        int countA = 0, countE = 0, countI = 0, countO = 0, countU = 0;
        int x;
        while ((x = fin.read()) != -1) {
        	char ch = Character.toLowerCase((char) x);
            switch (ch) {
                case 'a':
                    countA++;
                    break;
                case 'e':
                    countE++;
                    break;
                case 'i':
                    countI++;
                    break;
                case 'o':
                    countO++;
                    break;
                case 'u':
                    countU++;
                    break;
            }
        }
        System.out.println("a: " + countA);
        System.out.println("e: " + countE);
        System.out.println("i: " + countI);
        System.out.println("o: " + countO);
        System.out.println("u: " + countU);
    }
}

// --------- Content from second file ---------

package com.rc.boxunbox;

public class Unboxing {
public static void main(String[] args) {
	char a='a';
	Character b;
	b=Character.valueOf(a);
	Character c;
	c=a;
	System.out.println(a);
	System.out.println(b.toString());//to represent non-primitive toString() method is called
	System.out.println(c.toString());
}
}
