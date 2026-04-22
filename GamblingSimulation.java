import java.util.Random;

public class GamblingSimulation {

    static final int STAKE = 100;
    static final int BET = 1;
    static final int DAYS_IN_MONTH = 20;
    static final int WIN_LIMIT = STAKE + (STAKE / 2);   // 150
    static final int LOSS_LIMIT = STAKE - (STAKE / 2);  // 50

    static Random random = new Random();

    static int[] dailyResults = new int[DAYS_IN_MONTH];
    static int totalMonthAmount = 0;

    public static void main(String[] args) {
        System.out.println("Welcome to Gambling Simulation Program");

        playUntilGamblerStops();
    }

    // UC1
    public static void showStakeAndBet() {
        System.out.println("Every day gambler starts with stake: $" + STAKE);
        System.out.println("Every game bet is: $" + BET);
    }

    // UC2
    public static int betOnce(int cash) {
        int outcome = random.nextInt(2); // 0 = lose, 1 = win

        if (outcome == 1) {
            cash += BET;
        } else {
            cash -= BET;
        }

        return cash;
    }

    // UC3
    public static int playForOneDay() {
        int cash = STAKE;

        while (cash > LOSS_LIMIT && cash < WIN_LIMIT) {
            cash = betOnce(cash);
        }

        return cash - STAKE;
    }

    // UC4
    public static void playForOneMonth() {
        totalMonthAmount = 0;

        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            dailyResults[day] = playForOneDay();
            totalMonthAmount += dailyResults[day];
        }

        System.out.println("\nAfter " + DAYS_IN_MONTH + " days, total amount won/lost: $" + totalMonthAmount);
    }

    // UC5
    public static void showDaysWonAndLost() {
        System.out.println("\nDays won and lost:");

        for (int day = 0; day < DAYS_IN_MONTH; day++) {
            if (dailyResults[day] > 0) {
                System.out.println("Day " + (day + 1) + " : Won $" + dailyResults[day]);
            } else {
                System.out.println("Day " + (day + 1) + " : Lost $" + Math.abs(dailyResults[day]));
            }
        }
    }

    // UC6
    public static void showLuckiestAndUnluckiestDay() {
        int luckiestDay = 0;
        int unluckiestDay = 0;
        int maxWin = dailyResults[0];
        int maxLoss = dailyResults[0];

        for (int day = 1; day < DAYS_IN_MONTH; day++) {
            if (dailyResults[day] > maxWin) {
                maxWin = dailyResults[day];
                luckiestDay = day;
            }

            if (dailyResults[day] < maxLoss) {
                maxLoss = dailyResults[day];
                unluckiestDay = day;
            }
        }

        System.out.println("\nLuckiest day: Day " + (luckiestDay + 1) + " with amount $" + maxWin);
        System.out.println("Unluckiest day: Day " + (unluckiestDay + 1) + " with amount $" + maxLoss);
    }

    // UC7
    public static void playUntilGamblerStops() {
        int month = 1;

        showStakeAndBet();

        while (true) {
            System.out.println("\n===== Month " + month + " =====");

            playForOneMonth();
            showDaysWonAndLost();
            showLuckiestAndUnluckiestDay();

            if (totalMonthAmount > 0) {
                System.out.println("Gambler won this month, so will continue next month.");
                month++;
            } else {
                System.out.println("Gambler did not win this month, so stops gambling.");
                break;
            }
        }
    }
}