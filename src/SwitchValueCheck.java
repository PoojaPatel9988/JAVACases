import java.util.Scanner;

public class SwitchValueCheck
{
    public static void main(String[]args)
    {
        String msg= """
                Enter i for integer value
                Enter f for float value
                Enter d for double value :
                """;
        Scanner sc=new Scanner(System.in);
        System.out.print(msg);
        char choice=sc.next().charAt(0);


        switch(choice)
        {
            case 'i':
                System.out.print("enter integer value :");
                int integerValue=sc.nextInt();
                System.out.println("your integer value is : " + integerValue);
                break;
            case 'f':
                System.out.print("enter float value :");
                float floatValue=sc.nextFloat();
                System.out.println("your float value is : " + floatValue);
                break;
            case 'd':
                System.out.print("enter double value :");
                double doubleValue= sc.nextDouble();
                System.out.println("your double value is : " + doubleValue);
                break;
            default:
                System.out.println("invalid character. Please,choice 'i' , 'f' and 'd' ");

        }
    }
}