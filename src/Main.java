import org.w3c.dom.ls.LSOutput;

import javax.swing.plaf.ScrollBarUI;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/>
public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Ülesanne 1"); //  ülesanne 1
        System.out.println("Jane Doe");

/// ///
        System.out.println("Ülesanne 5");// ülesanne 5
        int seconds = 60;
        int minutes = 60;
        int hours = 24;
        int days = 365;

        int X = seconds * minutes * hours * days;
        System.out.println("There are " + X + " seconds in a year");

/// ///
        System.out.println("Ülesanne 9");// ülesanne 9
        System.out.print("Type a number: ");
        int first = Integer.parseInt(reader.nextLine());   // Reads a line from the users keyboard

        System.out.print("Type second number: ");
        int second = Integer.parseInt(reader.nextLine()); // Reads a string variable from the keyboard and transfers it to an integer
        double result = (double) first / second;
        System.out.println("Division: " + first + " / " + second + " = " + result);

/// ///
        System.out.println("Ülesanne 10");// ülesanne 10
        System.out.print("Type the radius: ");
        int radius = Integer.parseInt(reader.nextLine());
        double circumference = 2 * Math.PI * radius;
        System.out.println("Circumference: " + circumference);

/// ///
        System.out.println("Ülesanne 14");// ülesanne 14
        System.out.print("Type a number: ");
        int number = Integer.parseInt(reader.nextLine());
        if (number > 0) {
            System.out.println("The number is positive");
        } else {
            System.out.println("The number is negative");
        }

/// ///
        System.out.println("Ülesanne 16");// ülesanne 16
        System.out.print("Type a number: ");
        int numberForU6 = Integer.parseInt(reader.nextLine());
        int remainder = numberForU6 % 2;
        if (remainder == 0) {
            System.out.println("The number is even");
        } else {
            System.out.println("The number is odd");
        }

/// ///
        System.out.println("Ülesanne 18");// ülesanne 18
        System.out.print("Type the points(0-60): ");
        int points = Integer.parseInt(reader.nextLine());
        if (points < 0 || points > 60) {
            System.out.println("The points have to be between 0 and 60");
        } else if (points >= 50) {
            System.out.println("Grade: 5. Outstanding!");
        } else if (points >= 45) {
            System.out.println("Grade: 4. Good.");
        } else if (points >= 40) {
            System.out.println("Grade: 3. Okay but you can do better.");
        } else if (points >= 35) {
            System.out.println("Grade: 2. Better not slack off.");
        } else if (points >= 30) {
            System.out.println("Grade: 1. Go read a book!");
        } else {
            System.out.println("Grade: failed. And you should feel bad...");
        }

/// ///
        System.out.println("Ülesanne 19");// ülesanne 19
        System.out.print("How old are you: ");
        int age = Integer.parseInt(reader.nextLine());
        if (age <0 || age > 120) {
            System.out.println("Impossible! You either a fetus or a vampire");
        } else {
            System.out.println("OK");
        }
/// ///
        System.out.println("Ülesanne 21");// ülesanne 21
        System.out.println("Type a year: ");
        int year = Integer.parseInt(reader.nextLine());
        if (year % 400 != 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("It's not a leapyear.");
        } else {
            System.out.println("It's a leapyear.");
        }

/// ///
        System.out.println("Ülesanne 22");// ülesanne 22
        while (true) {
            System.out.print("Type the password (or 'quit' to quit): ");
            String password = reader.nextLine();
            if (password.equals("quit")) {
                System.out.println("pffft, quitter...");
                break;
            } else if (password.equals("carrot")) {
                System.out.println("Right! The secret is 'trg evpxebyyrq!'(ROT-13)");
                break;
            } else {
                System.out.println("Wrong!");
            }
        }

/// ///26, 29, 30, 32, 36, 37, 39, 41
        System.out.println("Ülesanne 26");// ülesanne 26
        System.out.println("Add numbers. if you want to quit, add 0(zero)");
        int sum = 0;
        while (true) {
            int read = Integer.parseInt(reader.nextLine());
            if (read == 0) {
                break;
            }
            sum = sum + read;
            // DO SOMETHING HERE

            System.out.println("Sum now: " + sum);
        }

        System.out.println("Sum in the end: " + sum);

/// ///
        System.out.println("Ülesanne 29");// ülesanne 29
        int numberEvens = 0;
        while (numberEvens < 1000) {
            numberEvens = numberEvens + 2;
            System.out.println(numberEvens);
        }

/// ///
        System.out.println("Ülesanne 30");// ülesanne 30
        System.out.println("Up to what number would you like?:");
        int start = Integer.parseInt(reader.nextLine());
        int numberUp = 0;
        while (numberUp < start) {
            numberUp ++;
            System.out.println(numberUp);
        }

/// ///
        System.out.println("Ülesanne 32");// ülesanne 32
        System.out.println("Until what number would you like?:");
        int n = Integer.parseInt(reader.nextLine());
        int sumU32 = 0;
        int i = 1;
        while (i <= n) {
            sumU32 += i;
            i++;
        }
        System.out.println("Sum is: " + sumU32);


/// ///
        System.out.println("Ülesanne 36");// ülesanne 36
        System.out.println("Type any positive single digit numbers(or '-1' to quit):");
        int sumU36 = 0;
        int iU36 = 0;
        int odds = 0;
        while (true) {
            int digit = Integer.parseInt(reader.nextLine());
            if (digit == -1) {
                break;
            }
            if (digit < 1 || digit > 9) {
                System.out.println("Type any positive single digit numbers(or '-1' to quit):");
                continue;
            }
            sumU36 = sumU36 + digit;
            iU36++;
            int remU36 = digit % 2;
            if (remU36 != 0) {
                odds++;
            }
        }
        System.out.println("Thx and cya");
        System.out.println("The sum is: " + sumU36);
        System.out.println("How many numbers: " + iU36);
        int avg = sumU36 / iU36;
        System.out.println("Avg: " + avg);
        System.out.println("Number of odd numbers: " + odds);

/// ///
        System.out.println("Ülesanne 37");// ülesanne 37
        rageAgainst();

/// ///
        System.out.println("Ülesanne 39.1");// ülesanne 39.1
        lines();

        System.out.println("Ülesanne 39.2");// ülesanne 39.2
        int sidesize = 4;
        square(sidesize);

        System.out.println("Ülesanne 39.3");// ülesanne 39.3
        int width = 17;
        int height = 3;
        printRectangle(width, height);

        System.out.println("Ülesanne 39.4");// ülesanne 39.4
    }

/// ///
    public static void rageAgainst() { // ülesanne 37
        System.out.println("**** you, I won't do what you tell me - Zach de la Rocha");
    }

/// ///
        // System.out.println("Ülesanne 39");// ülesanne 39
    public static void printStars() {
        System.out.print("*");
    }
    public static void printManyStars (int amount) {
        int i = 0;
        while ( i < amount ) {
            printStars();
            i++;
        }
        System.out.println();
    }
    public static void lines () {
        printManyStars(5);
        printManyStars(3);
        printManyStars(9);
    }

/// ///
    public static void square (int sidesize) {
        int i = 0;
        while (i < sidesize) {
            printManyStars(sidesize);
            i++;
        }
    }

    public static void printRectangle (int width, int height) {
        int i = 0;
        while (i < height) {
            printManyStars(width);
            i++;
        }
    }


/// ///
        // System.out.println("Ülesanne 41");// ülesanne 41


/// ///
}