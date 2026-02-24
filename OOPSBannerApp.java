/**
 * OOPSBannerApp
 * UC8 - Uses HashMap to store character patterns
 * and renders banner using a function.
 *
 * @author Prachi Shaw
 * @version 8.0
 */

import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    // Centralized Pattern Storage using HashMap
    private static final Map<Character, String[]> patternMap = new HashMap<>();

    static {
        patternMap.put('O', new String[]{
                " OOOOO ",
                " O   O ",
                " O   O ",
                " O   O ",
                " OOOOO "
        });

        patternMap.put('P', new String[]{
                " PPPPP ",
                " P   P ",
                " PPPPP ",
                " P     ",
                " P     "
        });

        patternMap.put('S', new String[]{
                " SSSSS ",
                " S     ",
                " SSSSS ",
                "     S ",
                " SSSSS "
        });
    }

    public static void main(String[] args) {

        String word = "OOPS";
        renderBanner(word);

    }

    // Rendering Function using nested loops
    public static void renderBanner(String word) {

        int height = 5;

        for (int row = 0; row < height; row++) {

            for (int i = 0; i < word.length(); i++) {

                char ch = word.charAt(i);

                if (patternMap.containsKey(ch)) {
                    System.out.print(patternMap.get(ch)[row] + "  ");
                }

            }

            System.out.println();
        }
    }
}