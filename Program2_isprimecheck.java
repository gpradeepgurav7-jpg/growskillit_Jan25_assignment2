package assignment2;
public class Program2_isprimecheck {
	    /**
	     * Checks if a given number is prime.
	     *
	     * @param num The number to check.
	     * @return 1 if the number is prime, 0 otherwise.
	     */
	    public static int isPrime(int num) {
	        // Numbers less than 2 are not prime.
	        if (num <= 1) {
	            return 0;
	        }

	        // Check for factors from 2 up to the square root of the number.
	        // If a factor is found, the number is not prime.
	        for (int i = 2; i * i <= num; i++) {
	            if (num % i == 0) {
	                return 0;
	            }
	        }

	        // If no factors are found, the number is prime.
	        return 1;
	    }

	    public static void main(String[] args) {
	        int result1 = isPrime(13);
	        int result2= isPrime(12);
	            System.out.println(result1 + " is a prime number.");
	            System.out.println(result2 + " is not a prime number.");
	        }
	        
	    }
	

