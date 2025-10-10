import java.util.Random; // imports the generator

public class DieRoller
{
    public static void main(String[] args)
    {
        Random Randy = new Random(); // names the generator, "Randy"

        // create and assigns variables:
        int die1 = 1;
        int die2 = 2;
        int die3 = 3;
        int sum = die1 + die2 + die3;
        int rollNumber = 0;
        boolean done = false;

        // print the table header:
        System.out.println("Roll   Die1   Die2   Die3   Sum  ");
        System.out.println("---------------------------------");

        do
        {
            rollNumber++; // makes the roll number count up by one as the program loops
            die1 = Randy.nextInt(6) + 1; // generates random number 1
            die2 = Randy.nextInt(6) + 1; // generates random number 2
            die3 = Randy.nextInt(6) + 1; // generates random number 3
            sum = die1 + die2 + die3; // adds all the random numbers and stores it in a value called "sum"
            System.out.printf("%4d %6d %6d %6d %5d", rollNumber, die1, die2, die3, sum); // makes the values print in certain spots in the table
            System.out.println(); // makes a new line so that the numbers are listed in columns and not all in one row
            if(die1 == die2 && die2 == die3) // this case is only true if all three numbers are the same (a triple)
            {
                done = true; // makes done true so that the loop ends
            }
        } while (!done); // in other words, the loop will not be over until done is true
    }
}