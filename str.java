import java.util.*;
class Str
{
  public static void main(String args[])
  {
      Scanner sc = new Scanner(System.in);
      String name = sc.nextLine();
   // System.out.println("Hello "+name);
   // System.out.print(name.charAt(0));
   // System.out.print(name.charAt(1));
      for (int i=0;i<(name.length()/2;i++)
       {
         System.out.print(name.charAt(i));
       }
  }
}
