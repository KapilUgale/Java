
import java.util.Scanner;

class Program3
{
public static void main(String agrs[])
{
Scanner obj = new Scanner(System.in);
System.out.println("Enter Username : ");
String username = obj.next();
System.out.println("Enter Password : ");
String pass = obj.next();
System.out.println("Username is : " +username + " Password is : "+pass);
}
}