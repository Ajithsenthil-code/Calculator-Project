import java.util.Scanner;

public class Calculator
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int choice;
        Double number1,number2;
        do
        {
            System.out.println("calculator Menu :");
            System.out.println("1. Addition :");
            System.out.println("2.Subtraction :");
            System.out.println("3.Multiplication :");
            System.out.println("4. Devision :");
            System.out.println("5. Exit");
            System.out.println("Enter the choice :");
            choice = sc.nextInt();
            if(choice>=1 && choice<=4)
            {
                System.out.println("Enter the first number :");
                number1 = sc. nextDouble();
                System.out.println("Enter the Second number :");
                number2 = sc.nextDouble();
            }
            else
            {
                continue;
            }
            switch (choice) 
            {
                case 1 :
                System.out.println("Result = " + (number1 + number2));
                break;
                    case 2 :
                    System.out.println("Result = " + (number1 - number2));
                    break;
                    case 3 :
                    System.out.println("Resilt = " + (number1 * number2));
                    break;
                    case 4 :
                    if (number2 !=0)
                    {
                        System.out.println("Result = " + (number1 / number2));
                        break;
                    }
                    else
                    {
                        System.out.println("Cannot divide by zero");
                        break;
                    }
                    case 5 :
                    {
                        System.out.println("existing of calculator :");
                        break;
                    }
                    default:
                    {
                        System.out.println("Invaid choice ");
                    }
                }
                    
            }
            while (choice !=5);
        }
    
            
        }
