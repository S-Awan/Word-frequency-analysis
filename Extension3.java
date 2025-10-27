/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class is the third extension. It uses linear probing hash map
 * to count the frequency of words in a text file.
 * How to run:     java Extension3
 */

import java.util.ArrayList;

public class Extension3 {
    public static void main(String[] args) {
        //String filename = "CLEANED_reddit_comments_2015.txt";

        String filename = "CLEANED_shakespeare.txt";

        WordCounter wc = new WordCounter("HashMapExtension"); // Using linear probing hash map

        ArrayList<String> words = wc.readWords(filename);

        double runtime = wc.buildMap(words);

        System.out.println("Runtime: " + runtime + " milliseconds");
    }
}