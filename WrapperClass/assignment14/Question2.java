package assignment14;

public class Question2 {
    public void wrapperToPrimitive()
    {
        Double num1=45.5;
        double num2=45.5;

        int num3=(int)num2;
        System.out.println("Double Object :-"+num1);
        System.out.println("Double Primitive :-"+num2);
        System.out.println("Integer Primitive :-"+num3);
    }

    public static void main(String[] args){
        Question2 q2=new Question2();
        q2.wrapperToPrimitive();
    }
}
