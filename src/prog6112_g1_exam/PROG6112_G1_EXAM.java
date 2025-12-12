package prog6112_g1_exam;

import Question_2.Question_2;
import java.util.Scanner;

public class PROG6112_G1_EXAM 
{

    public static void main(String[] args) 
    {
        int[][] operations = new int[2][3];
        operations[0][0] = 320;
        operations[0][1] = 175;
        operations[0][2] = 380;
        operations[1][0] = 210;
        operations[1][1] = 125;
        operations[1][2] = 360;
        
        
        IOperations report = new Operations();
        
        System.out.println("Please enter the operation results to display:");
        System.out.println("1) Total Operations");
        System.out.println("2) Average Operations");
        System.out.println("3) Max Operations");
        System.out.println("4) Min Operations");
        Scanner Input = new Scanner(System.in);
        String input = Input.next();
        Input.close();
        System.out.println("HOSPITAL OPERATIONS APPLICATION");
        System.out.println("-------------------------------");
        if (input.equals("1"))
        {
            System.out.println("Total Operations" + report.TotalOperations(operations));
        }
        else
            if (input.equals("2"))
        {
            System.out.println("Average Operations: " + report.AverageOperations(operations));
        }
        else
            if (input.equals("3"))
        {
            System.out.println("Max Operations: " + report.MaxOperations(operations));
        }
        else
            if (input.equals("4"))
        {
            System.out.println("Min Operations: " + report.MinOperations(operations));
        }
        else
        {
            System.out.println("Invalid input, please try again");
        }
        System.out.println("-------------------------------");
        
        new Question_2();
        
    }
    
}
