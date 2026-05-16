import java.io.*;
import java.util.*;
import java.lang.*;

class StringRev{

 public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter string");
    String s1;
    s1=sc.nextLine();
   
    String rev="";
    for(int i=s1.length()-1;i>=0;i--){
      rev=rev + s1.charAt(i);
    }
    System.out.println("enter string :"+s1);
    System.out.println("revers string :"+rev);
    }
 }
