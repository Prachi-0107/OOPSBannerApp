public class OOPSBannerApp {

    public static void main(String[] args) {
        printOOPS();
    }

    // UC5 - Combined Array Declaration & Initialization
    public static void printOOPS() {

        String[] banner = {

                String.join("   ", " ***** ", " ***** ", " ****** ", " ***** "),
                String.join("   ", "*     *", "*     *", "*     *", "*     *"),
                String.join("   ", "*     *", "*     *", "*     *", "*     *"),
                String.join("   ", "*     *", "*     *", "******  ", " ***** "),
                String.join("   ", " ***** ", " ***** ", "*       ", "     * ")

        };

        for (String line : banner) {
            System.out.println(line);
        }
    }
}