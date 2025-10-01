3. Calculate the sum of the digits of a given number.
   Example: If input is 1234, the output should be 1 + 2 + 3 + 4 = 10.

public class SumOfDigitsExample 
{
    public static void main(String[] args)
 {
        int num = 987; 
        int sum = 0;
        int temp = num;
        int count = 0;
        int[] digits = new int[10]; 

     
        while (temp != 0)
 {
            digits[count] = temp % 10;
            sum += digits[count];
            temp /= 10;
            count++;
        }

        System.out.print("Sum of digits: ");

        for (int i = count - 1; i >= 0; i--) 
{
            System.out.print(digits[i]);

            if (i != 0)
 {
                System.out.print(" + ");
            }
        }
        System.out.println(" = " + sum);
    }
}
