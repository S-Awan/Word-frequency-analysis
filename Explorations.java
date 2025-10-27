/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class explores the performance of the BSTMap and HashMap
 * data structures by comparing the time it takes to build a map and the maximum
 * depth of the map.
 * How to run:     java Explorations <exploration number>
 */

import java.util.ArrayList;

public class Explorations {

    public static void exploration1() {
        String filename = "CLEANED_reddit_comments_2015.txt";
        WordCounter wc = new WordCounter("HashMap");
        ArrayList<String> words = wc.readWords(filename);
        wc.buildMap(words);
        words = wc.getTop10();

        filename = "CLEANED_shakespeare.txt";
        WordCounter wc2 = new WordCounter("HashMap");
        ArrayList<String> words2 = wc2.readWords(filename);
        wc2.buildMap(words2);
        words2 = wc2.getTop10();
        System.out.println("Table of top 10 words and their counts: \nReddit comments, Shakespeare");
        for (int i = 0; i < 10; i++) {
            System.out.println(words.get(i) + " | " + words2.get(i));
        }
    }

    public static void exploration2and3() {
        double totalTimeBST = 0;
        double totalTimeHashMap = 0;
        double totalMaxDepthBST = 0;
        double totalMaxDepthHashMap = 0;
        String filename = "CLEANED_shakespeare.txt";
        System.out.println("Running 10 tests on " + filename + " to compare BST and HashMap \n");
        System.out.println("Run. BST Time, HashMap Time, Max Depth BST, Max Depth HashMap");

        for (int i = 0; i < 10; i++) {
            WordCounter wc = new WordCounter("BST");
            ArrayList<String> words = wc.readWords(filename);
            double bstResult = wc.buildMap(words);
            int maxDepthBST = wc.maxDepth();

            WordCounter wc2 = new WordCounter("HashMap");
            double hashmapResult = wc2.buildMap(words);
            int maxDepthHashMap = wc2.maxDepth();

            totalTimeBST += bstResult;
            totalTimeHashMap += hashmapResult;
            totalMaxDepthBST += maxDepthBST;
            totalMaxDepthHashMap += maxDepthHashMap;
            System.out.println(
                    i + 1 + ". " + bstResult + ", " + hashmapResult + ", " + maxDepthBST + ", " + maxDepthHashMap);
        }

        System.out.println(
                "Average BST Time: " + totalTimeBST / 10 + " Average HashMap Time: " + totalTimeHashMap / 10
                        + " Average Max Depth BST: " + totalMaxDepthBST / 10 + " Average Max Depth HashMap: "
                        + totalMaxDepthHashMap / 10);

        filename = "CLEANED_reddit_comments_2015.txt";
        System.out.println("\nRunning 10 tests on " + filename + " to compare BST and HashMap \n");
        System.out.println("Run. BST Time, HashMap Time, Max Depth BST, Max Depth HashMap");
        for (int i = 0; i < 10; i++) {
            WordCounter wc = new WordCounter("BST");
            ArrayList<String> words = wc.readWords(filename);
            double bstResult = wc.buildMap(words);
            int maxDepthBST = wc.maxDepth();

            WordCounter wc2 = new WordCounter("HashMap");
            double hashmapResult = wc2.buildMap(words);
            int maxDepthHashMap = wc2.maxDepth();

            totalTimeBST += bstResult;
            totalTimeHashMap += hashmapResult;
            totalMaxDepthBST += maxDepthBST;
            totalMaxDepthHashMap += maxDepthHashMap;
            System.out.println(
                    i + 1 + ". " + bstResult + ", " + hashmapResult + ", " + maxDepthBST + ", " + maxDepthHashMap);
        }
        System.out.println(
                "Average BST Time: " + totalTimeBST / 10 + " Average HashMap Time: " + totalTimeHashMap / 10
                        + " Average Max Depth BST: " + totalMaxDepthBST / 10 + " Average Max Depth HashMap: "
                        + totalMaxDepthHashMap / 10);
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java Explorations <exploration number>");
            System.exit(1);
        }
        if (args[0].equals("1")) {
            exploration1();
        } else if (args[0].equals("2")) {
            exploration2and3();
        }
    }
}
