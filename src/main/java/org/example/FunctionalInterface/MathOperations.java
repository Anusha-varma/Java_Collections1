package org.example.FunctionalInterface;
import java.util.*;
import java.util.function.BinaryOperator;

public class MathOperations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        while(true){
            System.out.print("Enter option:\n 1:add\n 2:sub\n 3:divide\n 4:multiply\n 5:power\n 6:exit\n ");
            int op=sc.nextInt();

            if(op==1){
                BinaryOperator<Double> add=(a1,b1)->a1+b1;
                System.out.print(add.apply(a,b)+"\n");
            }
            else if(op==2){
                BinaryOperator<Double> sub=(a1,b1)->a1-b1;
                System.out.print(sub.apply(a,b)+"\n");
            }
            else if(op==3)
            {
                BinaryOperator<Double> divide=(a1,b1)->a1/b1;
                System.out.print(divide.apply(a,b)+"\n");
            }
            else if(op==4)
            {
                BinaryOperator<Double> multiply=(a1,b1)->a1*b1;
                System.out.print(multiply.apply(a,b)+"\n");
            }
            else if(op==5)
            {
                BinaryOperator<Double> power=(a1,b1)->Math.pow(a1,b1);
                System.out.print(power.apply(a,b)+"\n");
            }
            else
                break;
        }

    }
}
