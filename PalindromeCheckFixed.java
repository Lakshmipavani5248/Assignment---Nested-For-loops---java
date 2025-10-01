5. Check if a number is a palindrome or not.
   

public class PalindromeCheckFixed
 {
    public static void main(String[] args)
 {
        int num = 121; 
        int temp = num;
        int reversed = 0;

        
        while (temp != 0)
 {
            int digit = temp % 10;
            reversed = reversed * 10 + digit;
            temp /= 10;
        }

        
        if (num == reversed)
 {
            System.out.println(num + " is a palindrome.");
        } 
else 
{
            System.out.println(num + " is not a palindrome.");
        }
    }
}

Sample Input/Output:

Input: 121
Output:121 is a palindrome.


