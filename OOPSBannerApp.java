public class OOPSBannerApp {

    public static void main(String[] args) {
        printOOPS();
    }

    // UC4 - Using Array and Loop
    public static void printOOPS() {

        String[] banner = {

                String.join("   ",
                        " ***** ",
                        " ***** ",
                        " ****** ",
                        " ***** "),

                String.join("   ",
                        "*     *",
                        "*     *",
                        "*     *",
                        "*     *"),

                String.join("   ",
                        "*     *",
                        "*     *",
                        "*     *",
                        "*     *"),

                String.join("   ",
                        "*     *",
                        "*     *",
                        "******  ",
                        " ***** "),

                String.join("   ",
                        " ***** ",
                        " ***** ",
                        "*       ",
                        "     * ")
        };

        // Enhanced for-loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}