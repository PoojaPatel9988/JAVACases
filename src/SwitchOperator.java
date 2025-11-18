import java.util.Scanner;

public class SwitchOperator
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        String operator;
        int number1, number2,result;



        System.out.println("Enter -,+,%,*,/ : to calculate between two number : ");
        operator = sc.nextLine();

        switch(operator)
        {
            case "-" :
                System.out.println("Enter number 1st is : ");
                number1=sc.nextInt();

                System.out.println("Enter number 2nd is : ");
                number2=sc.nextInt();
                result=number1 - number2;
                System.out.println("The sub of two number is : " + result);
                break;
            case "+" :
                System.out.println("Enter number 1st is : ");
                number1=sc.nextInt();

                System.out.println("Enter number 2nd is : ");
                number2=sc.nextInt();
                result=number1 + number2;
                System.out.println("The sum of two number is : " + result);
                break;
            case "*" :
                System.out.println("Enter number 1st is : ");
                number1=sc.nextInt();

                System.out.println("Enter number 2nd is : ");
                number2=sc.nextInt();
                result=number1 * number2;
                System.out.println("The multiply of two number is : " + result);
                break;
            case "/" :
                System.out.println("Enter number 1st is : ");
                number1=sc.nextInt();

                System.out.println("Enter number 2nd is : ");
                number2=sc.nextInt();
                result=number1 / number2;
                System.out.println("The divide of two number is : " + result);
                break;
            case "%" :
                System.out.println("Enter number 1st is : ");
                number1=sc.nextInt();

                System.out.println("Enter number 2nd is : ");
                number2=sc.nextInt();
                result=number1 % number2;
                System.out.println(" remainder is : " + result);
                break;
            default:
                System.out.println("Invalid input");
        }
    }
}