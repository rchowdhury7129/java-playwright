import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//https://leetcode.com/problemset/

public class Main {

    public static void main(String[] args) {

        String word = "Playwright";
        int stringLength = word.length();

        System.out.println(convertToUppercase(word));
        System.out.println(convertToLowercase(word));
        System.out.println(stringLength);

        for (int i = 0; i < word.length(); i++){
            System.out.println(word.charAt(i));
        }

        word = word.toLowerCase();
        int count = 0;
        for (int i = 0; i < word.length(); i++) {

            if (word.charAt(i) == 'p') {
                count++;
            }
        }
        System.out.println("how many times P appeared: " + count);

        String word2 = "Banana";

        HashMap<Character,Integer> map = new HashMap<>();
        for (int i = 0; i < word.length(); i++) {
            char eachLetter = word2.charAt(i);

            if (!map.containsKey(eachLetter)) {
                map.put(eachLetter, 1);
            }
            else {
                int value = map.get(eachLetter);
                value++;
                map.put(eachLetter, value);
            }
        }
        System.out.println("The map values are: " + map);
    }


    public static String convertToUppercase(String str) {
        return str.toUpperCase();
    }

    public static String convertToLowercase(String str) {
        return str.toLowerCase();
    }

    public static void arrayList(){
        List<Integer> list = new ArrayList<>();
        //add, update remove, get (
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        System.out.println("The elements in my list are: " + list); //[10, 20, 30, 40,50]

        System.out.println("get 1 returns: " + list.get(3));
        list.remove(3);
        System.out.println("The elements in my list are: " + list);

        HashMap<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("secret", "abc123");
        headers.put("userName", "json123");
        headers.put("Passwrod", "2233");
    }

    public static int compareNum(int a, int b) {
        if (a <= b) {
            return b;
        } else return a;
    }

}