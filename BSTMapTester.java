import java.util.Collections;
import java.util.LinkedList;
import java.util.Random;

public class BSTMapTester {
    
    public static void test1(){
        System.out.println("-".repeat(30) + "\nTest1: ");

        String expectedResult = "\t\t<1 -> 1>\n\t<2 -> 2>\n\t\t<3 -> 3>\n<4 -> 4>\n\t\t<5 -> 5>\n\t<6 -> 6>\n\t\t<7 -> 7>";
        System.out.println("Expected result: \n" + expectedResult );
        System.out.println( "-".repeat(10) );

        MapSet<Integer, String> map = new BSTMap<>();
        for(int i : new int[] {4, 2, 6, 1, 3, 5, 7}){
            map.put(i, "" + i);
        }
        System.out.println("Your result: \n" + map );
        System.out.println("-".repeat(30));
    }

    public static void test2(){
        //Note: This one is implemented for you, but you need to figure out what it should look like!
        System.out.println("-".repeat(30) + "\nTest2: ");
        BSTMap<Integer, String> map = new BSTMap<>();
        for(int i : new int[] {1, 2, 3, 4, 5, 6, 7}){
            map.put(i, "" + i);
        } System.out.println(map);
        System.out.println("size: " + map.size() + " == " + 7);
        System.out.println("maxDepth: " + map.maxDepth() + " == " + 7);
        System.out.println("entrySet: " + map.entrySet());
        System.out.println("-".repeat(30));
    }

    public static void test3() {

        System.out.println("-".repeat(30) + "\nTest3: ");
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[] { 1, 2, 3, 4, 5, 6, 7 }) {
            map.put(i, "" + i);
        }

        System.out.println("Before removing: " + map);

        map.remove(1);
        System.out.println("After removing 1: " + map);
        System.out.println("size: " + map.size() + " == " + 6);

        map.remove(3);
        System.out.println("After removing 3: " + map);
        System.out.println("size: " + map.size() + " == " + 5);

        map.remove(5);
        System.out.println("After removing 5: " + map);
        System.out.println("size: " + map.size() + " == " + 4);

        map.remove(7);

        System.out.println("After removing 7: " + map);
        System.out.println("size: " + map.size() + " == " + 3);

        map.remove(2);
        System.out.println("After removing 2: " + map);
        System.out.println("size: " + map.size() + " == " + 2);

        map.remove(4);
        System.out.println("After removing 4: " + map);
        System.out.println("size: " + map.size() + " == " + 1);

        map.remove(6);
        System.out.println("After removing 6: " + map);
        System.out.println("size: " + map.size() + " == " + 0);

        System.out.println("-".repeat(30));

    }

    public static void test4() {

        System.out.println("-".repeat(30) + "\nTest4: ");
        BSTMap<Integer, String> map = new BSTMap<>();
        for (int i : new int[] { 1, 2, 3, 4, 5, 6, 7 }) {
            map.put(i, "" + i);
        }

        System.out.println("Before removing: " + map);

        System.out.println("Removing 1: " + map.remove(1) + " == 1");
        System.out.println("Removing 3: " + map.remove(3) + " == 3");

        System.out.println("Removing 5: " + map.remove(5) + " == 5");
        System.out.println("Removing 7: " + map.remove(7) + " == 7");

        System.out.println("Removing 2: " + map.remove(2) + " == 2");
        System.out.println("Removing 4: " + map.remove(4) + " == 4");
        System.out.println("Removing 6: " + map.remove(6) + " == 6");
    }

    public static void main(String[] args){
        test1();
        test2();
        test3();
        test4();
    }

}
