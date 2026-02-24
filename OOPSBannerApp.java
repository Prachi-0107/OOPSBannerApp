ppublic class OOPSBannerApp {

    public static void main(String[] args) {
        printBanner();
    }

    // UC6 - Static Helper Methods
    public static void printBanner() {

        String[] O = buildO();
        String[] P = buildP();
        String[] S = buildS();

        // Loop to print combined banner
        for (int i = 0; i < O.length; i++) {
            System.out.println(
                    String.join("   ",
                            O[i],
                            O[i],
                            P[i],
                            S[i]
                    )
            );
        }
    }

    // Helper method for letter O
    public static String[] buildO() {
        return new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        };
    }

    // Helper method for letter P
    public static String[] buildP() {
        return new String[]{
                "****** ",
                "*     *",
                "****** ",
                "*       ",
                "*       "
        };
    }

    // Helper method for letter S
    public static String[] buildS() {
        return new String[]{
                " ***** ",
                "*       ",
                " ***** ",
                "      *",
                " ***** "
        };
    }
}