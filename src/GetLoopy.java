public class GetLoopy
{
    public static void main(String[] args)
    {
        // TASK 1
        for(int task1 = 0; task1 <= 30; task1 ++) // TASK 1
        {
            System.out.print(task1 + " ");
        }
        System.out.println();

        for(int task2 = 30; task2 >= 0; task2 = task2 - 1) // TASK 2
        {
            System.out.print(task2 + " ");
        }
        System.out.println();

        for(int task3 = 0; task3 <= 18; task3 = task3 + 3) // TASK 3
        {
            System.out.print(task3 + " ");
        }
        System.out.println();

        for(int task4 = 10; task4 >= 0; task4 = task4 - 2) // TASK 4
        {
            System.out.print(task4 + " ");
        }
        System.out.println();
        System.out.println("TASK 5");

        // TASK 5
        int row = 1;
        int column = 1;
        for(row = 1; row <= 5; row++)
        {
            System.out.print("* ");
            System.out.println();
            for(column = 0; column < row; column++)
            {
                System.out.print("* ");
            }
        }
        System.out.println();
        System.out.println("TASK 6");

        // TASK 6
        for(row = 1; row <= 5; row++) // row starts at 5 and counts down until it gets to zero
        {
            System.out.print("* "); // as it counts it prints an asterick and a space
            System.out.println(); // this makes whatever's next go to a new line
            for(column = 5; column > row; column = column - 1) // as the outer for loop counts down
            {
                System.out.print("* ");
            }
        }
        System.out.println();
        System.out.println("TASK 7");

        // TASK 7
        for(row = 1; row <= 5; row++)
        {
            System.out.print("* ");
            System.out.println();
            for(column = 4; column >= 1; column = column - 1)
            {
                System.out.print("* ");
            }
        }
    }
}