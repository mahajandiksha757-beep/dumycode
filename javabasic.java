import java.util.Scanner;
public class javabasic {
public static int multiply(int a , int b){
    int product = a*b;
    System.out.print("the product is = " + product);
    return product;
}
    public static void main(String args[]){
 Scanner sc = new Scanner(System.in);
 
 System.out.print("enter the value a : ");
int a = sc.nextInt();
System.out.print( "enter the value b : ");
int b = sc.nextInt();
multiply(a,b);
  

          
    }
}