/**
 * ConsoleUI utility class provides clean ANSI colors, framed banners,
 * aligned tables, and status badges for a modern console experience.
 */
public class ConsoleUI {
    // ANSI Color Codes
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String CYAN = "\u001B[36m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String GREEN = "\u001B[92m";
    public static final String YELLOW = "\u001B[93m";
    public static final String RED = "\u001B[91m";
    public static final String BLUE = "\u001B[94m";
    public static final String MAGENTA = "\u001B[95m";
    public static final String WHITE = "\u001B[97m";
    public static final String GRAY = "\u001B[90m";

    public static void printAppBanner() {
        System.out.println();
        System.out.println(BRIGHT_CYAN + "+============================================================+" + RESET);
        System.out.println(BRIGHT_CYAN + "|" + RESET + BOLD + WHITE + "        RIDE-SHARING / CAB BOOKING SYSTEM (MINI UBER)       " + RESET + BRIGHT_CYAN + "|" + RESET);
        System.out.println(BRIGHT_CYAN + "|" + RESET + GRAY  + "       Fast  |  Reliable  |  Bike  |  Car  |  CNG           " + RESET + BRIGHT_CYAN + "|" + RESET);
        System.out.println(BRIGHT_CYAN + "+============================================================+" + RESET);
    }

    public static void printMainMenu() {
        System.out.println();
        System.out.println(CYAN + "+---------------------- MAIN MENU ---------------------------+" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[1]" + RESET + " Register Passenger                                     " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[2]" + RESET + " View Passenger Information                             " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[3]" + RESET + " View Available Vehicles                                " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[4]" + RESET + " Book a Ride                                            " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[5]" + RESET + " View Ride History                                      " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[6]" + RESET + " View Total Earnings                                    " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + YELLOW + "[7]" + RESET + " View Drivers & Unique Destinations                     " + CYAN + "|" + RESET);
        System.out.println(CYAN + "|" + RESET + "  " + RED    + "[8]" + RESET + " Exit                                                   " + CYAN + "|" + RESET);
        System.out.println(CYAN + "+------------------------------------------------------------+" + RESET);
    }

    public static void printSectionHeader(String title) {
        System.out.println();
        System.out.println(BLUE + "+-- " + BOLD + WHITE + title + RESET + BLUE + " " + repeat("-", Math.max(4, 55 - title.length())) + "+" + RESET);
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + "[OK] " + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + "[ERROR] " + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(YELLOW + "[NOTICE] " + message + RESET);
    }

    public static void printInfo(String message) {
        System.out.println(BRIGHT_CYAN + "[INFO] " + message + RESET);
    }

    public static void printPrompt(String prompt) {
        System.out.print(BOLD + WHITE + prompt + RESET);
    }

    public static String repeat(String str, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
}
