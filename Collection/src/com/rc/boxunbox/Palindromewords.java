
package com.rc.boxunbox;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Palindromewords {
    public static void main(String[] args) throws IOException {
        String filePath = "C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\Unboxing.java";

        Set<String> palindromeWords = findPalindromeWords(filePath);

        System.out.println("Palindrome words in the file:");
        for (String word : palindromeWords) {
            System.out.println(word);
        }
    }

    public static Set<String> findPalindromeWords(String filePath) throws IOException {
        FileInputStream fin = new FileInputStream(filePath);
        StringBuilder sb = new StringBuilder();

        int x;
        while ((x = fin.read()) != -1) {
            sb.append((char) x);
        }
        fin.close();

        // Split the content by non-word characters to get words
        String[] words = sb.toString().split("\\W+");

        Set<String> palindromeSet = new HashSet<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                String lowerWord = word.toLowerCase();
                if (isPalindrome(lowerWord)) {
                    palindromeSet.add(word); // add original case word
                }
            }
        }

        return palindromeSet;
    }

    public static boolean isPalindrome(String word) {
        int left = 0, right = word.length() - 1;
        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
