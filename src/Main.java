import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int age = 0;
        System.out.println("Please enter your age: ");

        if(in.hasNextInt()) {
            age = in.nextInt();
            if(age >20) {
                System.out.println("You get a wristband! Don' lose it.");
            }
        }
    }
}