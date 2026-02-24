import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    public static void main(String[] args) {
        printBanner("OOPS");
    }

    // UC7 - Display Logic
    public static void printBanner(String word) {

        Map<Character, CharacterPatternMap> patternLibrary = initializePatterns();

        int height = 5;

        for (int row = 0; row < height; row++) {

            StringBuilder lineBuilder = new StringBuilder();

            for (char ch : word.toCharArray()) {

                CharacterPatternMap pattern = patternLibrary.get(ch);

                if (pattern != null) {
                    lineBuilder.append(pattern.getPattern()[row]);
                    lineBuilder.append("   ");
                }
            }

            System.out.println(lineBuilder);
        }
    }

    // Initialize all character patterns
    private static Map<Character, CharacterPatternMap> initializePatterns() {

        Map<Character, CharacterPatternMap> map = new HashMap<>();

        map.put('O', new CharacterPatternMap('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        }));

        map.put('P', new CharacterPatternMap('P', new String[]{
                "****** ",
                "*     *",
                "****** ",
                "*       ",
                "*       "
        }));

        map.put('S', new CharacterPatternMap('S', new String[]{
                " ***** ",
                "*       ",
                " ***** ",
                "      *",
                " ***** "
        }));

        return map;
    }

    // Static Inner Class (UC7 Requirement)
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }
}