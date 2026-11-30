public class AppTest {
    public static void main(String[] args) {
        int a = 10, b = 200;
        int sum = a + b; 
        System.out.println("Testing Java Applications");
        System.out.println("value of a: " + a);
        System.out.println("value of b: " + b);
        System.out.println("Calculated sum: " + sum);
        if (sum == 30) {
            System.out.println("Test passed");
        } else {
            throw new RuntimeException("Test Failed");
        }
    }
}
