class Employee{
int EmployeeID;
String name;
int Salary;
Employee(){
System.out.println("No parameter passed");
}
Employee(int id,String n,int s){
EmployeeID=id;
name=n;
Salary=s;
}
public static void main(String[] args){
Employee e=new Employee(101,"haritha",100000);
System.out.println(e.EmployeeID);
System.out.println(e.name);
System.out.println(e.Salary);
}
}