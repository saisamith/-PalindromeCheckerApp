import java.util.*;

public class UseCase13PalindromeCheckerApp {

    static boolean stackPalindrome(String str) {
        Stack<Character> stack = new Stack<>();

        for(char c : str.toCharArray())
            stack.push(c);

        for(char c : str.toCharArray())
            if(c != stack.pop())
                return false;

        return true;
    }

    static boolean dequePalindrome(String str) {
        Deque<Character> dq = new ArrayDeque<>();

        for(char c : str.toCharArray())
            dq.addLast(c);

        while(dq.size() > 1)
            if(dq.removeFirst() != dq.removeLast())
                return false;

        return true;
    }

    static boolean simplePalindrome(String str) {

        int start = 0;
        int end = str.length() - 1;

        while(start < end){
            if(str.charAt(start) != str.charAt(end))
                return false;

            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        long start1 = System.nanoTime();
        boolean r1 = stackPalindrome(input);
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        boolean r2 = dequePalindrome(input);
        long end2 = System.nanoTime();

        long start3 = System.nanoTime();
        boolean r3 = simplePalindrome(input);
        long end3 = System.nanoTime();

        System.out.println("Stack Result: " + r1 + " Time: " + (end1-start1));
        System.out.println("Deque Result: " + r2 + " Time: " + (end2-start2));
        System.out.println("Simple Result: " + r3 + " Time: " + (end3-start3));
    }
}