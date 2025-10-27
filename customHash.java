/*
 * Date: 04/26/2024
 * Name: Shahzaib Awan
 * Class: CS 231
 * Description: This class is an implementation of a custom hash function.
 * It takes a string as input and returns a hash value. it uses the ASCII values
 * of the characters in the string to calculate the hash value.
 * How to run:     java customHash
 */

 public class customHash {

    /**
     * This method calculates the hash value of a given string using the ASCII
     * values of the characters in the string.
     * @param input
     * @return
     */
    public static int customHash(String input) {
        int hash = 0;

        for (int i = 0; i < input.length(); i++) {
            hash = (hash + input.charAt(i)) % Integer.MAX_VALUE;
        }

        return hash;
    }

    /**
     * Main method to test the custom hash function.
     * @param args
     */
    public static void main(String[] args) {
        String input = "hello, world!";
        System.out.println("For the input: " + input);

        int customHashValue = customHash(input);
        System.out.println("Custom Hash: " + customHashValue);

        int builtInHashValue = input.hashCode();
        System.out.println("Built-in Hash: " + builtInHashValue);

        if (customHashValue == builtInHashValue) {
            System.out.println("Custom hash and built-in hash are the same.");
        } else {
            System.out.println("Custom hash and built-in hash are different.");
        }
    }
}
