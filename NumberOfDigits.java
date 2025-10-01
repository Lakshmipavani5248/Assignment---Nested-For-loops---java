4. Find the number of digits in a given number.


import java.util.Scanner;

public class NumberOfDigits 
{
    public static void main(String[] args) 
{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int num = sc.nextInt();

        if (num < 0)
 {
            num = -num; 
        }

        int count = 0;
        int temp = num;


        if (num == 0) 
{
            count = 1;
        }
 else
 {

            while (temp != 0)
 {
                temp /= 10;

                count++;
            }
        }

        System.out.println("Number of digits in " + num + " is " + count);
    }
}
