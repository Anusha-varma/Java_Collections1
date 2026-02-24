package org.example.FunctionalInterface;
import java.util.*;
import java.util.function.Function;

public class StringOP {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter data: ");
        String s=sc.next();
        while(true){
            System.out.print("Enter option:\n 1:shout\n 2:sleep\n 3:reverse\n 4:exit\n ");
           int op=sc.nextInt();

               if(op==1){
                   Function<String,String> shout=(s1)->s1.toUpperCase();
                   System.out.print(shout.apply(s)+"!!!\n");
               }
               else if(op==2){
                   Function<String,String> sleep=(s1)->s1.toLowerCase();
                   System.out.print(sleep.apply(s)+":(\n");

               }
               else if(op==3)
               {
                   Function<String,String> reverse=(s1)->{
                       StringBuilder sb=new StringBuilder(s1);
                       return sb.reverse().toString();
                   };
                   System.out.print(reverse.apply(s)+"\n");
               }
               else
                   break;


        }

    }
}
