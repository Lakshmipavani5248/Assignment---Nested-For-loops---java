1. Print numbers from 1 to 20, but skip the multiples of 3.



public class SkipMultiplesOfThree 
{
    public static void main(String[] args) 
{
        System.out.println("Numbers from 1 to 20 skipping multiples of 3:");

        for (int i = 1; i <= 20; i++) 
{
            if (i % 3 == 0)
 {
                continue; 

            }

            System.out.print(i + " ");
        }
    }
}
