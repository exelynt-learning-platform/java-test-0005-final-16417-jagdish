import java.util.Scanner;

class PoNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        String[] result = { "Positive", "Negative" };
        
        // signum gives -1,0,1 → convert to index 0,1,2 using +1
        System.out.println(result[(int)Math.signum(n) + 1]);
    }
}
