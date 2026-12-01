import java.util.ArrayList;
import java.util.Scanner;

public class quz {
    public static void main(String[]aegs){
        //Q1
        Scanner input=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER1");
        int number1=input.nextInt();
        System.out.println("ENTER THE NUMBER2");
        int number2=input.nextInt();
        System.out.println("ENTER THE NUMBER3");
        int number3=input.nextInt();
        if (number1>number2 && number1>number3){
            System.out.println("the largest number"+number1);
        }else if (number2>number1 && number2>number3){
            System.out.println(" the largest number is"+number2);
        }else
            System.out.println("the largest number"+number3);
        //Q2-------------------------------------------------------------------
        System.out.println("ENTER THE NAME");
        String name=input.next();
        System.out.println("ENTER THE index");
        int index=input.nextInt();
        System.out.println(name.charAt(index));
        //Q3-------------------------------------------------------------------
       int sum=0;
       System.out.println("enter the number");
        int Num=input.nextInt();
      for (int i=0;i<=Num;i++){
          if (Num!=-1){
              sum+=Num;
              Num=input.nextInt();
          }
      }
        System.out.println("the Total number is"+sum);


        //Q4-------------------------------------------------------------------
        int []array={10,-21,30,31,-25};

        for (int i=0;i<array.length;i++){
            if (array[i]>0){
                System.out.println(array[i]+" is positive number ");
            }else if (array[i]<0){
                System.out.println(array[i]+" is negative number");
            }

        }
        //Q5-------------------------------------------------------------------
        String [] OriginalArray={"Tuwaiq","Bootcamp","Student","JAVA"};
        for (String m:OriginalArray){
            if (m<4){
                System.out.println(m);
            }
        }
        }



    }
