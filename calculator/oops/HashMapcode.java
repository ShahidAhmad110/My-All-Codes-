package calculator.oops;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class HashMapcode {
    public static void main(String[] args) {

        String khan = "shahid ahmad Afghanistan pakistan hangu kohat peshawer";

        HashMap<Character, Integer> countvawel = new HashMap<>();

        for (int i = 0; i < khan.length(); i++){
            char currentCharacter = khan.toLowerCase().charAt(i);

            if (currentCharacter == 'a'|| currentCharacter == 'e' || currentCharacter == 'i' || currentCharacter == 'o' || currentCharacter == 'u') {
//                int currentCount =  countvawel.getOrDefault(currentCharacter, 0) + 1;

                if(countvawel.get(currentCharacter) == null)
                    countvawel.put(currentCharacter, 1);
                else{
                    countvawel.put(currentCharacter, countvawel.get(currentCharacter) + 1);
                }

                if (countvawel.containsKey(currentCharacter))
                    countvawel.put(currentCharacter, countvawel.get(currentCharacter) + 1);
                else {
                    countvawel.put(currentCharacter, 1);
                }
            }
        }

        for(Character c: countvawel.keySet()){
            System.out.println("Character: " + c);
        }

        for(Integer c: countvawel.values()){
            System.out.println("Value : " + c);
        }

        for (Map.Entry<Character, Integer> hashMap: countvawel.entrySet()){
            System.out.println("Key, Value: " + hashMap.getKey().toString().toUpperCase() + ", " + hashMap.getValue());
        }
        System.out.println(countvawel);

    }
}