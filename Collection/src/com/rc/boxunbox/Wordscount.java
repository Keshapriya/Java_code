package com.rc.boxunbox;
import java.io.FileInputStream;
import java.io.IOException;

public class Wordscount {
	
	    public static void main(String[] args) throws IOException {
	        String filePath = "C:\\Users\\kesha\\eclipse-workspace\\Collection\\src\\com\\rc\\boxunbox\\Unboxing.java";

	        // Count and print the number of words in the file
	        int wordCount = countWords(filePath);
	        System.out.println("Number of words in the file: " + wordCount);
	    }

	    public static int countWords(String filePath) throws IOException {
	        FileInputStream fin = new FileInputStream(filePath);
	        StringBuilder sb = new StringBuilder();

	        int x;
	        while ((x = fin.read()) != -1) {
	            sb.append((char) x);
	        }
	        fin.close();

	        // Split the content by non-word characters (anything other than letters, digits, or underscore)
	        // This will give an array of words
	        String[] words = sb.toString().split("\\W+");

	        // Handle the case where the file might be empty or contain no words
	        if (words.length == 1 && words[0].isEmpty()) {
	            return 0;
	        }

	        return words.length;
	    }
	}
