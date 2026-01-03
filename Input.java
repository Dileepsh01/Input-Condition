import java.util.Scanner;

public class Input{
    public static void main (String[]args){
        System.out.println("enter you age ");
Scanner Input = new Scanner(System.in);
int age = Input.nextInt();

if(age >= 18){
    System.out.println( "you are allowed in club , Beacause your age is :" + age );

}
else { 
    System.out.println("your not allowed in club  Beacause your age is less than 18 ");
}



    }
}