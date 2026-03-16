import java.util.Scanner;
public class Paranthesis{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char stack[] = new char[s.length()];
        int top=-1;
        boolean valid=true;
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (ch=='(') {
                stack[++top]=ch;
            } 
            else if (ch==')'){
                if (top==-1){
                    valid=false;
                    break;
                }
                top--;
            }
        }
        if (top!=-1) 
        valid=false;
        if(valid)
            System.out.println("Valid");
        else
            System.out.println("Invalid");
    }
}
