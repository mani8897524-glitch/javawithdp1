public class SpaceEfficient {
    static int fibD(int n) {
        int prev2 = 0;
        int prev1 = 1;
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;

        for (int i = 2; i <= n; i++) {
            int current = prev2 + prev1;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }
static int fibD1(int n) {
        int prev3 = 0;
        int prev2 = 1;
        int prev1 = 1;
        if (n == 0)
            return 0;
        if (n == 1||n == 2)
            return 1;

        for (int i = 3; i <= n; i++) {
            int current = prev3 + prev2 + prev1;
            prev3 = prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {
        int ans = fibD(6);
        int ans1 = fibD1(6);
        System.out.println(ans1);
        System.out.println(ans);
    }
}
