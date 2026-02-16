import java.util.Scanner;
public class root_calculator
{
    public static void main(String[] args)
    {
        try (Scanner read = new Scanner(System.in)) 
        {
            while(true)
            {
                System.out.println("Hello");
                System.out.println("Welcome to Root Calculator");
                System.out.println();
                System.out.println("Type Number");
                double no=read.nextDouble();
                System.out.println();
                if(no>=0)
                {
                    System.out.println("Type Numerator");
                    double numerator=read.nextDouble();
                    System.out.println();
                    System.out.println("Type Denominator");
                    double denominator=read.nextDouble();
                    read.nextLine();
                    if(denominator==0)
                    {
                        System.out.println("Denominator can't be zero");
                        System.out.println("Try again");
                        System.out.println();
                    }
                    else
                    {
                        System.out.println("power= "+numerator);
                        System.out.println("       ---");
                        System.out.println("       "+denominator);
                        double a=Math.pow(no,numerator/denominator);
                        System.out.println();
                        System.out.println("Ans is "+a);
                        System.out.println();
                    }
                }
                if(no<0)
                {
                    System.out.println("This Calculator donesn't support Negative Values");
                    System.out.println();
                }
                System.out.println("Do you want to leave root Calculator then Type exit");
                System.out.println("If you want to Continue then Type anything to Restart");
                String ans=read.nextLine();
                System.out.println();
                if(ans.equalsIgnoreCase("exit"))
                {
                    System.out.println("Thank you");
                    System.out.println("Bye");
                    break;
                }
            }
        }
    }
}
