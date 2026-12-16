import java.util.Scanner;
class Student2{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int add,sub,mul,modulo,div;
System.out.println("Enter an number: ");
int n1=sc.nextInt();
System.out.println("Enter an number: ");int n2=sc.nextInt();
add=n1+n2;
sub=n1-n2;
mul=n1*n2;div=n1/n2;
modulo=n1%n2;
System.out.println("Addition:"+add);
System.out.println("Subtraction:"+sub);
System.out.println("Multiply:"+mul);
System.out.println("Division:"+div);
System.out.println("Modulo:"+modulo);
}
}


