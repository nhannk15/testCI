package com.example.demo01;

public class MathUtil {
    
    public static Long getFactorial(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("Invalid Argument. N must be between 0 - 20");
        }

        if (n == 0 || n == 1) {
            return 1L;
        }

        Long product = 1L;
        for (int i = 1; i <=n; i++) {
            product *= i;
        }
        return product;
    }
}
