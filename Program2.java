import java.util.Scanner;

class Program2
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter age : ");
        int age = obj.nextInt();
        System.out.println("Enter percentages : ");
        float per = obj.nextFloat();

        System.out.println("Age is : "+ age + " Percentages are :" + per);

    }
}
