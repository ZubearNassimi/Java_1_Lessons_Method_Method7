package Lessons.Method;

import javax.swing.*;

public class Method7
{
    public static void max(double a, double b) // max method with Input but no return type, thus VOID for return type.
    {
        if (a>b)
            System.out.println("Maximum of "+a+" and "+b+" is "+a);
        else
            System.out.println("Maximum of "+a+" and "+b+" is "+b);
    }
    public static void main (String[]args)
    {
        double n1 = Double.parseDouble(JOptionPane.showInputDialog("Enter first number"));
        double n2 = Double.parseDouble(JOptionPane.showInputDialog("Enter second number"));

        max(n1,n2); // no equal sign or variable(result) needed. because method does not return anything.
    }
}
//if your method has a return type. then there should be a return statement under if statement
//Here there is no return type, thus we put print statement.
//after If statement, you can only have one print statement.
