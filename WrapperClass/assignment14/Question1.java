package assignment14;
import java.util.Scanner;
public class Question1 {

    public void primitiveToWrapper()
    {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        Integer num2=sc.nextInt();

        Integer num3=num1;

        System.out.println("NUM 1 PRIMITIVE:-"+num1);
        System.out.println("NUM 2 OBJECT:-"+num2);
        System.out.println("NUM 3 OBJECT:-"+num3);
    }

    static void main(String[] args) {
        Question1 q1=new Question1();
        q1.primitiveToWrapper();
    }
}
