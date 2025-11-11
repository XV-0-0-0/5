import java.util.Scanner;

public class Task_5 {
    public static void main(String[] args) {
        System.out.println("Enter word:");
        Scanner sc = new Scanner(System.in);
        String word = sc.nextLine();
        word = word.toLowerCase();
        char[] world = new char[word.length()]; // створюємо масив з чарів

        for (int i = 0; i < word.length(); i++) {
            world[i] = word.charAt(i); // для кожного елементу масиву присво.ємо відповідну букву зі слова
        }

        boolean isPalindrome = true;
        for (int i = 0; i < world.length; i++) {
            if (!(world[i] == world[world.length - 1 - i])) {
                isPalindrome = false;
                break;
            }
        }
        if(isPalindrome)
            System.out.println("Your word is Palindrome: " + word);
        else
            System.out.println("Your word is not Palindrome: " + word);
    }
}
