import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main() throws InterruptedException {

        Scanner scanner = new Scanner(System.in);

        int balance = 100;
        int bet;
        String[] row;
        int payout;
        String playAgain;

        System.out.println("************************");
        System.out.println(" Welcome to Java Slots! ");
        System.out.println("Symbols: 🍒 🍉 🍓 ⭐ 7️⃣");
        System.out.println("************************");

        while(balance>0){
            System.out.println("Current balance: $" + balance);
            System.out.print("Enter bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if(bet>balance){
                System.out.println("INSUFFICIENT FUNDS!");
                continue;
            }
            else if(bet<=0){
                System.out.println("Bet amount must be greater than 0");
                continue;
            }
            else{
                balance -= bet;
            }
            row = spinRow();
            System.out.println("Spinning...");
            Thread.sleep(1000);
            printRow(row);
            payout = getPayout(row,bet);
            if(payout>0){
                System.out.println("You won $" + payout + "!");
                balance +=payout;
            }
            else{
                System.out.println("You lost this round...");
            }
            System.out.print("Would you like to play again? (Y/N): ");
            playAgain = scanner.nextLine().toUpperCase();
            if(!playAgain.equalsIgnoreCase("Y")){
                break;
            }
        }
        System.out.println("Thank you for playing!");
        int winnings = balance - 100;
        System.out.println("*********************************");
        System.out.println("Your total winnings: $" + winnings);
        System.out.println("Your final balance is: $"+balance);
        System.out.println("*********************************");

        scanner.close();
    }
    static String[] spinRow(){
        String[] symbols = {"🍒", "🍉", "🍓", "⭐", "7️⃣"};
        String[] row = new String[3];
        Random random = new Random();
        for(int i =0;i< row.length;i++){
            row[i] = symbols[random.nextInt(0,5)];
        }
        return row;
    }
    static void printRow(String[] row){
        System.out.println("**************");
        System.out.println(" "+ row[0]+ " | "+ row[1]+ " | "+ row[2]);
        System.out.println("**************");
    }
    static int getPayout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "🍒" -> bet*3;
                case "🍉" -> bet*4;
                case "🍓" -> bet*5;
                case "⭐" -> bet*10;
                case "7️⃣" -> bet*20;
                default -> throw new IllegalStateException("Unexpected value: " + row[0]);
            };
        }
        else if(row[0].equals(row[1])){
            return switch(row[0]){
                case "🍒" -> bet*2;
                case "🍉" -> bet*3;
                case "🍓" -> bet*4;
                case "⭐" -> bet*5;
                case "7️⃣" -> bet*10;
                default -> throw new IllegalStateException("Unexpected value: " + row[0]);
            };
        }
        else if(row[1].equals(row[2])){
            return switch(row[1]){
                case "🍒" -> bet*2;
                case "🍉" -> bet*3;
                case "🍓" -> bet*4;
                case "⭐" -> bet*5;
                case "7️⃣" -> bet*10;
                default -> throw new IllegalStateException("Unexpected value: " + row[0]);
            };
        };
        return 0;
    }
}
