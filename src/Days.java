import java.util.Scanner;

public class Days
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int i;
        System.out.println("Enter any number in 1 to 7 is : ");
        i=sc.nextInt();

        switch(i)
        {
            case 1:
                System.out.println("1st day is sunday");
                break;
            case 2:
                System.out.println("2nd day is monday");
                break;
            case 3:
                System.out.println("3rd day is tuesday");
                break;
            case 4:
                System.out.println("4th day is wednesday");
                break;
            case 5:
                System.out.println("5th day is thirsday");
                break;
            case 6:
                System.out.println("6th day is friday");
                break;
            case 7:
                System.out.println("7th day is saturday");
                break;
            default:
                System.out.println("Invalid input");
        }

    }
}