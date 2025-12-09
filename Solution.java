class Solution {
    public boolean isPrime(int n) {

        if (n <= 1) return false;  // 0,1,- numbers are not prime

        int count = 0;

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                count++;
                if (n / i != i) count++;
            }
        }

        return count == 2;
    }
}
