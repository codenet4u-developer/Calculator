import java.util.Scanner;
class Program{
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    double n1,n2,add,sub,mutl,div;
    System.out.println("Enter 1st number:");
    n1=sc.nextInt();
    System.out.println("select option(+,-,*,/) ");
    char op=sc.next().charAt(0);
    System.out.println("Enter 2nd number:");
    n2=sc.nextInt();
    double result=0;
    if (op=='+') {
        
        result=n1+n2;
    }else if (op=='-') {
        result=n1-n2;
    }else if (op=='*') {
        result=n1*n2;
    }else if (op=='/'){
        if (n2!=0) {
            result=n1/n2;
        } else {
            System.out.println("Eror division by 0");
        }
    }else{
        System.out.println("invalid operator!");
    }
    System.out.println(n1+""+op+""+n2+"="+result);

}
}