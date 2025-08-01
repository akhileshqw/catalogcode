import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

public class test_verification {
    public static void main(String[] args) {
        // Create a test case with incorrect secret value
        List<Point> points = new ArrayList<>();
        points.add(new Point(1, new BigInteger("10")));
        points.add(new Point(2, new BigInteger("20")));
        points.add(new Point(3, new BigInteger("30")));
        
        // Test with correct secret (should be 0 for this polynomial: f(x) = 0 + 10x)
        BigInteger correctSecret = BigInteger.ZERO;
        boolean result1 = verifySecret(correctSecret, points);
        System.out.println("Verification with correct secret (0): " + result1);
        
        // Test with incorrect secret
        BigInteger incorrectSecret = BigInteger.valueOf(5);
        boolean result2 = verifySecret(incorrectSecret, points);
        System.out.println("Verification with incorrect secret (5): " + result2);
    }
    
    private static boolean verifySecret(BigInteger secret, List<Point> points) {
        // For small cases, we can try to verify by reconstructing the polynomial
        try {
            // Use a different prime for verification
            BigInteger prime = new BigInteger("1000000007");
            
            // Check the first point
            Point firstPoint = points.get(0);
            int x = firstPoint.x;
            
            // Construct polynomial coefficients
            BigInteger[] coefficients = new BigInteger[points.size()];
            coefficients[0] = secret.mod(prime); // Constant term
            
            // Use finite differences to compute higher-order coefficients
            BigInteger[][] differences = new BigInteger[points.size()][points.size()];
            
            // Initialize first column with y values
            for (int i = 0; i < points.size(); i++) {
                differences[i][0] = points.get(i).y.mod(prime);
            }
            
            // Calculate differences
            for (int j = 1; j < points.size(); j++) {
                for (int i = 0; i < points.size() - j; i++) {
                    differences[i][j] = differences[i+1][j-1].subtract(differences[i][j-1]).mod(prime);
                    if (differences[i][j].compareTo(prime.divide(BigInteger.valueOf(2))) > 0) {
                        differences[i][j] = differences[i][j].subtract(prime);
                    }
                }
            }
            
            // Calculate coefficients using differences
            for (int i = 1; i < points.size(); i++) {
                BigInteger coef = differences[0][i];
                BigInteger factorial = BigInteger.ONE;
                
                for (int j = 1; j <= i; j++) {
                    factorial = factorial.multiply(BigInteger.valueOf(j)).mod(prime);
                }
                
                // Calculate modular inverse of factorial
                BigInteger factorialInv = factorial.modInverse(prime);
                coefficients[i] = coef.multiply(factorialInv).mod(prime);
            }
            
            // Evaluate polynomial at the first point
            BigInteger result = coefficients[0];
            BigInteger xPower = BigInteger.ONE;
            
            for (int i = 1; i < coefficients.length; i++) {
                xPower = xPower.multiply(BigInteger.valueOf(x - (i - 1))).mod(prime);
                result = result.add(coefficients[i].multiply(xPower)).mod(prime);
            }
            
            // Check if the result matches the expected y value
            if (!result.equals(firstPoint.y.mod(prime))) {
                System.out.println("Verification failed: Polynomial does not pass through point x=" + 
                                  firstPoint.x + ": Expected " + firstPoint.y.mod(prime) + ", got " + result);
                return false;
            }
            
            return true;
        } catch (Exception e) {
            System.out.println("Verification error: " + e.getMessage());
            return false;
        }
    }
    
    static class Point {
        int x;
        BigInteger y;
        
        Point(int x, BigInteger y) {
            this.x = x;
            this.y = y;
        }
    }
}