import java.util.Scanner;

class Calculator{
    double num1;
    double num2;
    
    Calculator(double num1,double num2){
        this.num1=num1;
        this.num2=num2;
    }
    double add(){
        return num1+num2;
    }
    double subtract(){
        return num1-num2;
    }
    double multiply(){
        return num1*num2;
    }
    double divide(){
        return num1/num2;
    }
    
}
public class Main {
    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
        
        System.out.print("Enter First Number:");
        double num1=input.nextDouble();
        
        System.out.print("Enter Second Number:");
        double num2=input.nextDouble();
        
        Calculator calc=new Calculator(num1,num2);
        
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");
        
        System.out.print("Enter Choice:");
        int choice=input.nextInt();
        
        double result=0;
        
        if(choice==1){
            result=calc.add();
            System.out.println("Result="+result);
        }
        else if(choice==2){
            result=calc.subtract();
            System.out.println("Result="+result);
        }
        else if(choice==3){
            result=calc.multiply();
            System.out.println("Result="+result);
        }
        else if(choice==4){
          if(num2==0){
              System.out.println("Division by Zero is Not Allowed!");
          }
          else{
              result=calc.divide();
              System.out.println("Result="+result);
          }
        }
        else{
            System.out.println("Invalid Choice!");
        }
        input.close();
    }
}