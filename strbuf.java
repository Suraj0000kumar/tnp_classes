// lets learn string buffer in java-its class is present java.lang package we use its object in our code 
// methods used in string buffer 
//


import java.util.*;
class Strbuff
{
 public static void main(String args[])
  {
    Scanner sc = new Scanner(System.in);
    //StringBuffer sb = new StringBuffer("Java");

    //using append method 
    //sb.append(" DSA");
    //System.out.print("After append "+ sb);

    //using insert method
    //sb.insert(5,"with");
    //System.out.println("After insertion "+ sb);
  
    // using replace method
    //sb.


   
    // using delete method
    //sb.delete(0,5);
    //System.out.println("After deletion "+ sb);
 
    //using reverse method
    //sb.reverse();
    //System.out.println("After reversing "+sb);
 
    //using capacity method
    //System.out.println("Capacity is "+ sb);
  
    //using length method
    //System.out.println("length is " + sb);
    
    String word = sc.nextLine();
    System.out.println("Reverse is ");
    for(int i=(word.length()-1);i>=0;i--)
     {
        System.out.print( word.charAt(i));
     }
      
  }
}







