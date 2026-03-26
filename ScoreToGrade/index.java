package ScoreToGrade;
import java.util.Scanner;

class index{

    static String grade(int s){
        if (s >= 90) return "A";
        else if(s >= 80) return "B";
        else if(s >= 70) return "C";
        else if(s >= 60) return "D";
        else return "F";
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
       
        while (true) {
            System.out.println("Enter score (0-100) or type \"exit\" to quit");
            String input = scan.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Program ended");
                break;
            }
            try{
                int s = Integer.parseInt(input);
                if (s < 0 || s >100) {
                    System.out.println("Invalid score! Enter 1-100 only.");
                    continue;
                }
                String g = grade(s);
                System.out.println(g + " Grade.");
            }catch(NumberFormatException e){
                System.out.println("Invalid input! Enter a  number (0-100) or \"exit\".");
            }
            
        }
        scan.close();

    }
}