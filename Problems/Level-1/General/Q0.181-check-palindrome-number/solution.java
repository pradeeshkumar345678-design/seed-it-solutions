/**
 * Problem: Q0.181 - Check Palindrome Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String s= new Scanner(System.in).next();
       String rev = new StringBuilder(s).reverse().toString();
       System.out.println(s.equals(rev)?"Yes":"No");
        
    }
}
