
//example:1//

import java.util.*;
public class Name         
{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
String name =sc.nextLine();
int age=sc.nextInt();

System.out.println(age);
}
}
//.next is a function that means it takes only one token ..
//.nextLine that means it executes complete line //
//(System.in) that means giving input while running//
//nextInt();
//nextFloat();
//that means giving input as integer type and float type//



//ex:1//
import java.util.*;

public class IfElseExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a == b) {
            System.out.println("equal");
        }
        else {
            if (a < b) {
                System.out.println("less");
            }
            else {
                System.out.println("greater");
            }
        }
    }
}





//ex:2//

import java.util.*;
public class IfElseCondition{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
{
int x=sc.nextInt();
if(x%2==0)
{
System.out.println("even number");
}else{
System.out.println("not even it is a odd number");
}
}
}
}


//ex:3//

import java.util.*;
public class IfElse{
public static void main(String[]args){
Scanner sc = new Scanner(System.in);
{
int age=sc.nextInt();
if(age>18){
System.out.println("can be registered for any thing");
}
else{
System.out.println("cannot be registered for any thing");
}
}
}
}


//ex:4//
import java.util.*;
public class Operators {
public static void main (String[]args){
Scanner sc=new Scanner(System.in);
int a = sc.nextInt();
int b = sc.nextInt();
int c= sc.nextInt();
int sum=a+b+c;
int sub=a+b-c;
int mul=a*b*c;
System.out.println(sum);
System.out.println(mul);
System.out.println(sub);
}
}

public class Star{
    public static void main (String[]args){
        System.out.println("*\n**");
		System.out.println("***");
		System.out.println("***");
    }
}