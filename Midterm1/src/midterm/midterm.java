package midterm;
import java.util.Random;

public class midterm {

    public static void main(String[] args) {

        System.out.println("Lottery Game Example");

        int selectionCount = 18;
        int selectionBound = 64;
        Random picks = new Random();

        int lotterySelection[] = new int[selectionCount];

        int take3_prize = 1000;
        int take4_prize = 10000;
        int take5_prize = 100000;

        // =========================
        // WINNING PICKS (UNIQUE)
        // =========================
        System.out.println("Winning Picks:");
        for (int i = 0; i < selectionCount; i++) {
            boolean found = true;

            while (found) {
                int num = picks.nextInt(selectionBound) + 1;
                found = false;

                for (int j = 0; j < i; j++) {
                    if (lotterySelection[j] == num) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    lotterySelection[i] = num;
                }
            }

            System.out.print(lotterySelection[i] + " ");
        }
        System.out.println("\n");

        // =========================
        // TICKETS (last index = bonus)
        // =========================
        int take3[] = new int[4]; // 3 + bonus
        int take4[] = new int[5]; // 4 + bonus
        int take5[] = new int[6]; // 5 + bonus

        // =========================
        // GENERATE TAKE 3
        // =========================
        System.out.println("Take 3:");
        generateTicket(take3, 3, lotterySelection, picks);
        printArray(take3);

        // =========================
        // GENERATE TAKE 4
        // =========================
        System.out.println("Take 4:");
        generateTicket(take4, 4, lotterySelection, picks);
        printArray(take4);

        // =========================
        // GENERATE TAKE 5
        // =========================
        System.out.println("Take 5:");
        generateTicket(take5, 5, lotterySelection, picks);
        printArray(take5);

        // =========================
        // CHECK RESULTS
        // =========================
        checkWin(take3, 3, lotterySelection, take3_prize, "Take 3");
        checkWin(take4, 4, lotterySelection, take4_prize, "Take 4");
        checkWin(take5, 5, lotterySelection, take5_prize, "Take 5");
    }

    // =========================
    // GENERATE TICKET WITH BONUS
    // =========================
    public static void generateTicket(int[] ticket, int mainCount, int[] lottery, Random picks) {

        // Fill main numbers (unique)
        for (int i = 0; i < mainCount; i++) {
            boolean found = true;

            while (found) {
                int num = picks.nextInt(64) + 1;
                found = false;

                for (int j = 0; j < i; j++) {
                    if (ticket[j] == num) {
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    ticket[i] = num;
                }
            }
        }

        // Generate bonus from lotterySelection but NOT in ticket
        boolean validBonus = false;

        while (!validBonus) {
            int bonus = lottery[picks.nextInt(lottery.length)];
            validBonus = true;

            for (int i = 0; i < mainCount; i++) {
                if (ticket[i] == bonus) {
                    validBonus = false;
                    break;
                }
            }

            if (validBonus) {
                ticket[mainCount] = bonus; // last index = bonus
            }
        }
    }

    // =========================
    // PRINT ARRAY
    // =========================
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1) {
                System.out.print("| Bonus: " + arr[i]);
            } else {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println("\n");
    }

    // =========================
    // CHECK WIN LOGIC
    // =========================
    public static void checkWin(int[] ticket, int mainCount, int[] lottery, int basePrize, String label) {

        int matches = 0;

        // Count matches (ignore bonus index)
        for (int i = 0; i < mainCount; i++) {
            for (int j = 0; j < lottery.length; j++) {
                if (ticket[i] == lottery[j]) {
                    matches++;
                    break;
                }
            }
        }

        int prize = 0;

        if (matches == mainCount) {
            prize = basePrize;

            int bonus = ticket[mainCount];

            // Check if bonus matches lottery (it always will, but we keep logic clean)
            boolean hasBonus = false;

            for (int i = 0; i < lottery.length; i++) {
                if (lottery[i] == bonus) {
                    hasBonus = true;
                    break;
                }
            }

            if (hasBonus) {
                prize *= 10;
            }

            System.out.println(label + ": WIN! Matched " + matches + " → Prize: $" + prize);
        } else {
            System.out.println(label + ": LOST (Matched " + matches + ")");
        }
    }
}