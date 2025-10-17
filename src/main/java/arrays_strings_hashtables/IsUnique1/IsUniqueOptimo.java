package arrays_strings_hashtables.IsUnique1;

import java.util.HashSet;
import java.util.Set;

public class IsUniqueOptimo {

    private static int NUMBERS_OF_CHARS = 128;

    public static boolean IsUniqueOptimized(String s) {
        if (s.length() > NUMBERS_OF_CHARS) return false;

        Set<Character> characters = new HashSet<>();
        for(Character c : s.toCharArray()){
            if(characters.contains(c)) return false;
            System.out.println("El String si es único");

            characters.add(c);
        }
        System.out.println("El String no es único");
        return true;
    }
}
