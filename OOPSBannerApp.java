/**
 * OOPSBannerApp
 * UC3 - Prints "OOPS" banner using String.join()
 *
 * @author Prachi Shaw
 * @version 3.0
 */

public class OOPSBannerApp {

    public static void main(String[] args) {

        // Each line of the banner created using String.join()
        String line1 = String.join("  ",
                "OOOOO",
                "OOOOO",
                "PPPPP",
                "SSSSS");

        String line2 = String.join("  ",
                "O   O",
                "O   O",
                "P   P",
                "S");

        String line3 = String.join("  ",
                "O   O",
                "O   O",
                "PPPPP",
                "SSSSS");

        String line4 = String.join("  ",
                "O   O",
                "O   O",
                "P",
                "    S");

        String line5 = String.join("  ",
                "OOOOO",
                "OOOOO",
                "P",
                "SSSSS");

        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println(line5);
    }
}