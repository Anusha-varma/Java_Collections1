package org.example.FunctionalInterface;

import java.util.function.*;

public class Class {
    public static void main(String[] args){
        Greeting obj=()->System.out.print("Good Morning");
        obj.greet();

        Function<String,Integer> func=(s)->{ return s.length();};
        Integer res=func.apply("Helloworld");
        System.out.println("\nLength of the string is: "+res);

        Predicate<Integer> isEven=(n)->n%2==0;
        System.out.print(isEven.test(4));

        Consumer<String> con=(s)->System.out.print("Hello "+s);
        con.accept("Anusha");

        UnaryOperator<Integer> sq=(n)->n*n;
        Integer result=sq.apply(5);
        System.out.print(result);

        BinaryOperator<Integer> sub=(a, b)->a-b;
        Integer ans=sub.apply(9,8);
        System.out.print(ans);

        Supplier<String> greeting=()->"Welcome to Java!!!";
        System.out.println(greeting.get());
    }
}
