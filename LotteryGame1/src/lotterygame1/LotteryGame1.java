/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lotterygame1;
import java.util.Random;

/**
 *
 * @author administrator
 */
public class LotteryGame1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("Lottery Game Example");
        
        int selectionCount = 18;
        int lotterySelection[] = new int[selectionCount];
        int selectionBound = 64;
        Random seed = new Random();
        Random rv1 = new Random(selectionBound);
        Random bonus = new Random(selectionBound);
        int take3_prize = 1000;
        int take4_prize = 10000;
        int take5_prize = 100000;
        
        // Generates the Winning Picks
        System.out.println("Winning Picks : ");
        for(int i = 0; i < selectionCount; i++) {
            boolean found = true;

            while (found) {
                int num = rv1.nextInt(selectionBound) + 1;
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
            System.out.println();
        
        int take3[] = new int[3];
        int take4[] = new int[4];
        int take5[] = new int[5];
        
        
        
        
        // Generates Take 3
        System.out.println("Take 3: ");
        for(int i = 0; i < 3; i++) {
            boolean found = true;

            while (found) {
                int num = rv1.nextInt(selectionBound) + 1;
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
            System.out.println();
        
        
        // Generates Take 4
        System.out.println("Take 4: ");
        for(int i = 0; i < 4; i++) {
            boolean found = true;

            while (found) {
                int num = rv1.nextInt(selectionBound) + 1;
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
            System.out.println();
        
        
        // Generates Take 5
        System.out.println("Take 5: ");
        for(int i = 0; i < 5; i++) {
            boolean found = true;

            while (found) {
                int num = rv1.nextInt(selectionBound) + 1;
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
            System.out.println();
       
        int matches = 0;

        // Count how many numbers in take3 match lotterySelection
        for (int i = 0; i < take3.length; i++) {
            for (int j = 0; j < lotterySelection.length; j++) {
                if (take3[i] == lotterySelection[j]) {
                    matches++;
                    break; // stop checking this number once a match is found
                }
            }
        }

        // Base prize
        int prize = 0;

        if (matches == 3) {
            prize = take3_prize; // your predefined base prize

            // Check if bonus number is in take3
            for (int i = 0; i < take3.length; i++) {
                if (lotterySelection == bonus) {
                    prize *= 10; // multiply prize if bonus matches
                    break;
                }
            }

            System.out.println("Congrats! You matched " + matches + " numbers and won $" + prize);
        } else {
            System.out.println("Sorry, you lost.");
}
        }
        
        
    }
    
}
