/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: this class shows the reflection 1.
 * it shows the height of the BSTMap when random values are inserted.
 * How to run:     java Reflection
 */

import java.util.ArrayList;

public class Reflection {


    public static void averageHeight(int valuesCount){
        ArrayList<Integer> v = new ArrayList<>();

        int n = valuesCount;

        for (int i = 0; i < n; i++) {
            v.add(i);
        }

        int numSimulations = 1000;
        int heightsTotal = 0;

        for (int j = 0; j < numSimulations; j++) {
            @SuppressWarnings("unchecked")
            ArrayList<Integer> values = (ArrayList<Integer>) v.clone();
            BSTMap<Integer, Integer> bst = new BSTMap<>();

            while (!values.isEmpty()) {
                int index = (int) (Math.random() * values.size());
                bst.put(values.get(index), values.get(index));
                values.remove(index);
            }

            heightsTotal += bst.maxDepth();

        }
        System.out.println("Average height for " +n + " values rgew e : " + heightsTotal / numSimulations);
    }
    /**
     * main program
     * 
     * @param args command line argumnets
     */
    public static void main(String[] args) {
        for (int i = 1000; i <= 10000; i += 1000) {
            averageHeight(i);
        }
    }

}
