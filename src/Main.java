import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();
        int [] tab = new int[10];
        for (int i = 0; i < tab.length; i++) {
            tab[i] = rnd.nextInt(101);
        }

        int max = tab[0];
        int min = tab[0];
        for (int i = 0; i < tab.length; i++) {
            if (tab[i] > max) {
                max = tab[i];
            }
            if (tab[i] < min) {
                min = tab[i];
            }
        }

        printArray(tab);
        System.out.println("Max = " + max);
        System.out.println("Min = " + min);
    }

    public static void printArray(int[] tab) {
        for (int el: tab)
            System.out.print(el + " ");
        System.out.println();
    }
}