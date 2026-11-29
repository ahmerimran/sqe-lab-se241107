public class ResultChecker 
{
    public static String getResult(int marks, int attendance) 
    {
        String result;
        if (attendance < 75) {                  // node 1 (decision)
            result = "Not eligible";            // node 2
        } else if (marks >= 80) {               // node 3 (decision)
            result = "Distinction";             // node 4
        } else if (marks >= 50) {               // node 5 (decision)
            result = "Pass";                    // node 6
        } else {
            result = "Fail";                    // node 7
        }
        return result;                          // node 8
    }
    public static void main(String[] args) 
    {
        if (args.length != 2) {
            System.out.println("Usage: java ResultChecker.java marks attendance");
            return;
        }
        int marks = Integer.parseInt(args[0]);
        int attendance = Integer.parseInt(args[1]);
        System.out.println("Result: " + getResult(marks, attendance));
    }
}