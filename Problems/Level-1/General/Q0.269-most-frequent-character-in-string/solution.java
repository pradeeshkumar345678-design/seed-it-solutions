/**
 * Problem: Q0.269 - Most Frequent Character in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-26
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      if(sc.hasNextLine()) {
        String str = sc.nextLine();

        int[] freq = new int[256];

        for (int i = 0; i< str . length(); i++){
            char ch = str.charAt(i);
            if (ch != ' ') {
                freq[ch]++;
            }
        }
        char maxChar = ' ';
        int maxCount = -1;

        for (int i = 0; i < str.length(); i++) {
             char ch = str.charAt(i);
            if (ch != ' '&& freq[ch] > maxCount){
                maxCount = freq[ch];
                maxChar = ch;
            }
          
        }


        System.out.println( maxChar + ":" + maxCount);
          
          
          
          
        }
      }
}
