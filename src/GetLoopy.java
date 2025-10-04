public class GetLoopy {
    public static void main(String[] args) {
        for(int task = 0; task <= 30; task ++) {
            System.out.print(task + " ");
        }
        System.out.println("");
        for(int task2 = 30; task2 >= 0; task2 = task2 - 1) {
            System.out.print(task2 + " ");
        }
        System.out.println("");
        for(int task3 = 0; task3 <= 18; task3 = task3 + 3) {
            System.out.print(task3 + " ");
        }
        System.out.println("");
        for(int task4 = 10; task4 >= 0; task4 = task4 - 2) {
            System.out.print(task4 + " ");
        }
    }
}