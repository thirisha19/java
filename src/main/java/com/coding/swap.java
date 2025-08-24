package src.main.java.com;
import java.util.*;
class simple
{                         
  public static void swap(int n, int m){
    n=n+m;
    m=n-m;
    n=n-m;
    System.out.println("After the swap"+n);
    System.out.println("After the swap"+m);
  }
                                                                                                                                                               
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    System.out.println("Before the swap"+n);
    System.out.println("Before the swap"+m);
    swap(n,m);
    sc.close();
  }
}

