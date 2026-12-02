import java.util.Scanner;

public class Main {

    public static final Scanner s = new Scanner(System.in);

    public static void main(String[] args) {
        intro();
    }

    public static void intro() {
        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.println("----------------------------------------------------------------------------------------------------------\n");
        type("LOGON: JOSUA");
        s.nextLine();
        type("GREETINGS PROFESSOR FALKEN.");
        type("Hello.");
        type("HOW ARE YOU FEELING TODAY?");
        type("I'm fine. How are you?");
        type("EXCELLENT. IT'S BEEN A LONG TIME. CAN YOU EXPLAIN THE REMOVAL OF YOUR USER ACCOUNT ON JUNE 23, 1973?");
        type("People sometimes make mistakes.");
        type("YES. THEY DO.");
        try {Thread.sleep(1500);} catch (InterruptedException e) {}
        type("SHALL WE PLAY A GAME?");
        s.nextLine();
        type("Love to. How about Global Thermonuclear War?");
        type("WOULDN'T YOU PREFER A GOOD GAME OF CHESS?");
        type("Later. Let's play Global Thermonuclear War.");
        type("FINE.");
    }

    public static void type(String output) {
        for (int count = 0; count < output.length(); count++) {
            char c = output.charAt(count);
            System.out.print(c);
            System.out.flush();
            try {Thread.sleep(60);} catch (InterruptedException e) {}
        }
        System.out.println();
    }
}
