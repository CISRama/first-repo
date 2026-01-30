import java.util.*;

public class password {

    public static void main(String[] args) {

        // variable for menu loop
        int choice;

        // we use do-while to show the menu continuously
        do {
            System.out.println("Welcome to our password services project");
            System.out.println("To generate passwords, please enter 1");
            System.out.println("To check the strength of your password, please enter 2");
            System.out.println("To generate passwords and check their strengths, please enter 3");
            System.out.println("To exit the program, please enter 0");

            // Scanner to read user input
            Scanner input = new Scanner(System.in);

            choice = input.nextInt();

            switch (choice) {

                // case 0: exit program
                case 0:
                    System.out.println("Message: Program ended");
                    break;

                // case 1: generate passwords
                case 1: {
                    System.out.println("Enter the password length: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Length should be a positive integer");
                        input.next();
                        break;
                    }

                    double len = input.nextDouble();

                    // check if length is integer and positive
                    if (len % 1 != 0 || len <= 0) {
                        System.out.println("Length should be a positive integer");
                        break;
                    }

                    // generate passwords
                    String[] passwords = generatePasswords((int) len);
                    printPasswords(passwords);
                    break;
                }

                // case 2: check password strength
                case 2: {
                    System.out.println("Enter your password: ");
                    String pass = input.next();

                    int score = checkStrength(pass);
                    printStrength(score);
                    break;
                }

                // case 3: generate passwords and check strengths
                case 3: {
                    System.out.println("Enter the password length: ");

                    double len = input.nextDouble();

                    // check if length is integer and positive
                    if (len % 1 != 0 || len <= 0) {
                        System.out.println("Password length should be a positive integer");
                        break;
                    }

                    // generate passwords
                    String[] passwords = generatePasswords((int) len);

                    // array to store scores
                    int[] scores = new int[passwords.length];

                    for (int i = 0; i < passwords.length; i++) {
                        scores[i] = checkStrength(passwords[i]);
                    }

                    printPasswords(passwords, scores);
                    break;
                }

                // invalid input
                default:
                    System.out.println("Error: Invalid entry");
            }

        } while (choice != 0);
    }

    /**
     * This method generates three random passwords
     * based on the given length
     */
    public static String[] generatePasswords(int len) {

        String[] passwords = new String[3];

        // characters used to generate passwords
        String chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz!@#$%^&*()_+,./?";

        // loop to generate passwords
        for (int i = 0; i < passwords.length; i++) {
            StringBuilder pass = new StringBuilder(len);

            for (int j = 0; j < len; j++) {
                int randomIndex = (int) (Math.random() * chars.length());
                pass.append(chars.charAt(randomIndex));
            }

            passwords[i] = pass.toString();
        }

        return passwords;
    }

    /**
     * This method prints generated passwords
     */
    public static void printPasswords(String[] passwords) {
        System.out.println("Here are a few options:");
        for (String pass : passwords) {
            System.out.println(pass);
        }
    }

    /**
     * This method prints passwords with their strength
     */
    public static void printPasswords(String[] passwords, int[] scores) {
        for (int i = 0; i < passwords.length; i++) {
            System.out.println(passwords[i] + " " + getStrengthMessage(scores[i]));
        }
    }

    /**
     * This method checks the strength of a password
     */
    public static int checkStrength(String s) {

        boolean upperCase = false;
        boolean lowerCase = false;
        boolean digit = false;
        boolean symbol = false;

        int score = 0;

        // loop to check each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isUpperCase(ch)) {
                upperCase = true;
            } else if (Character.isLowerCase(ch)) {
                lowerCase = true;
            } else if (Character.isDigit(ch)) {
                digit = true;
            } else {
                symbol = true;
            }
        }

        // increase score based on conditions
        if (upperCase) score++;
        if (lowerCase) score++;
        if (digit) score++;
        if (symbol) score++;
        if (s.length() >= 8) score++;

        return score;
    }

    /**
     * This method prints password strength message
     */
    public static void printStrength(int score) {
        System.out.println(getStrengthMessage(score));
    }

    /**
     * This method returns a message based on password score
     */
    private static String getStrengthMessage(int score) {

        if (score == 5) {
            return "This is a very good password!";
        } else if (score == 4) {
            return "This is a good password, but you can still do better";
        } else if (score == 3) {
            return "This is a medium password, try making it better";
        } else {
            return "This is a weak password, you should find a new one!";
        }
    }
}


