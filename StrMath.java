import java.util.*;

/**
 * Date of last modification: 04/05/2026
 * The StrMath class does addition, multiplication, and factorial on strings symbolically. It uses hardcoded
 * lookup tables for single digit operations without using Java's built-in arithmetic operators.
 */
public class StrMath {
    //2d Array for the addition table
    private static final String[][] additionTable = {
            {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"},
            {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"},
            {"2", "3", "4", "5", "6", "7", "8", "9", "10", "11"},
            {"3", "4", "5", "6", "7", "8", "9", "10", "11", "12"},
            {"4", "5", "6", "7", "8", "9", "10", "11", "12", "13"},
            {"5", "6", "7", "8", "9", "10", "11", "12", "13", "14"},
            {"6", "7", "8", "9", "10", "11", "12", "13", "14", "15"},
            {"7", "8", "9", "10", "11", "12", "13", "14", "15", "16"},
            {"8", "9", "10", "11", "12", "13", "14", "15", "16", "17"},
            {"9", "10", "11", "12", "13", "14", "15", "16", "17", "18"}
    };

    //2d Array for the multiplication table
    private static final String[][] multTable = {
            {"0", "0", "0", "0", "0", "0", "0", "0", "0", "0"},
            {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"},
            {"0", "2", "4", "6", "8", "10", "12", "14", "16", "18"},
            {"0", "3", "6", "9", "12", "15", "18", "21", "24", "27"},
            {"0", "4", "8", "12", "16", "20", "24", "28", "32", "36"},
            {"0", "5", "10", "15", "20", "25", "30", "35", "40", "45"},
            {"0", "6", "12", "18", "24", "30", "36", "42", "48", "54"},
            {"0", "7", "14", "21", "28", "35", "42", "49", "56", "63"},
            {"0", "8", "16", "24", "32", "40", "48", "56", "64", "72"},
            {"0", "9", "18", "27", "36", "45", "54", "63", "72", "81"},
    };

    //Array for the number string (shifted the array to the right to prevent having to do -1 on the index)
    private static final String[] numbers = {"x", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Enter equations (type 'exit' to quit): ");

        while(true) {
            String input = sc.nextLine();
            if(input.equals("exit")) break;

            String[] inputArray = input.split(" ");
            String result = "";

            //Checks if there's no operator, OR if there's a first number and operator but no second number
            if(inputArray.length < 2 || ((inputArray[1].equals("+") || inputArray[1].equals("*")) && inputArray.length < 3) || inputArray.length > 3)  {
                System.out.println("Invalid input.");
                continue;
            }

            if(inputArray[1].equals("+")) {
                //If the input contains characters that aren't 0-9
                if(!inputArray[0].matches("[0-9]+") || !inputArray[2].matches("[0-9]+")) {
                    System.out.println("Invalid input.");
                    continue;
                }

                result = StrAdd(trimLeadingZeroes(inputArray[0].trim()), trimLeadingZeroes(inputArray[2].trim()));
            } else if(inputArray[1].equals("*")) {
                //If the input contains characters that aren't 0-9
                if(!inputArray[0].matches("[0-9]+") || !inputArray[2].matches("[0-9]+")) {
                    System.out.println("Invalid input.");
                    continue;
                }

                result = StrMult(trimLeadingZeroes(inputArray[0].trim()), trimLeadingZeroes(inputArray[2].trim()));
            } else if(inputArray[1].equals("!")) {
                //If the input contains characters that aren't 0-9
                if(!inputArray[0].matches("[0-9]+")) {
                    System.out.println("Invalid input.");
                    continue;
                }

                result = StrFact(trimLeadingZeroes(inputArray[0].trim()));
            } else {
                System.out.println("Invalid input.");
                continue;
            }

            System.out.println(input + " = " + result);
        }
    }

    /**
     * A method that adds two strings together.
     * It first checks if the input is valid, and trims any leading zeroes.
     * Then, it compares the lengths of both strings.
     * If one string is longer than the other, the shorter string is padded with leading zeroes.
     * Then, it enters a loop where the right most digit of both strings are passed into a helper function.
     * If the length of the returned string is two, the string is split into two variables, with first digit being the carry and the second digit
     * being appended onto total result.
     * Otherwise, the carry variable is set to zero, and the digit is prepended onto the total result.
     * Once the loop ends, it prepends any carry left onto the total result.
     * @param a The first string to add.
     * @param b The second string to add.
     * @return The total result after adding a and b.
     */
    public static String StrAdd(String a, String b) {
        String result = "";

        //For just single digit addition
        if(a.length() == 1 && b.length() == 1) {
            return addSingleDigit(a, b, "0");
        }

        //Padding the shorter string with '0's to make it the same length
        if(a.length() > b.length()) {
            b = String.format("%" + a.length() + "s", b).replace(" ", "0");
        }
        else if(b.length() > a.length()) {
            a = String.format("%" + b.length() + "s", a).replace(" ", "0");
        }

        //Initialise a carry variable (also resets to 0 whenever function is run)
        String carry = "0";

        //For the length of the first string
        for(int i = a.length() - 1; i >= 0; i--) {
            String tempResult = addSingleDigit(String.valueOf(a.charAt(i)), String.valueOf(b.charAt(i)), carry);

            //If there's two digits in the result
            if(tempResult.length() == 2) {
                carry = String.valueOf(tempResult.charAt(0));
                result = tempResult.charAt(1) + result;
            } else {
                carry = "0";
                result = tempResult.charAt(0) + result;
            }
        }

        //Add any leftover carry at the end of the calculation
        if(carry.equals("1")) {
            result = "1" + result;
        }

        //Return final result
        return result;
    }

    /**
     * A method that multiplies two strings together.
     * First, it checks if the input is valid, and trims any leading zeroes. Then, it enters a nested loop, with the first loop being the length
     * of the bottom string and the second loop being the length of the top
     * string. Then, multiplication is carried out on the right-most
     * digit of the bottom string and the digits on the top strings with the helper function.
     * If the length of the returned string is two, the string is split into two, with the first
     * digit being the carry and the second digit being prepended on to the partial result.
     * Once the inner loop finishes, any leftover carry is prepended on to partial result.
     * Then, the partial result is shifted right by appending zeroes equal to the difference
     * between the current digit's position and the rightmost position.
     * Then, the partial result is added on to the total result. The loop restarts until all the
     * digits from the bottom string have been multiplied with the digits from the top string.
     * @param a The first (top) string to multiply.
     * @param b The second (bottom) string to multiply.
     * @return The total result after multiplying a and b.
     */
    public static String StrMult(String a, String b) {
        String result = "0";

        //For the length of the bottom string
        for(int i = b.length() - 1; i >= 0; i--) {
            //Initialize variables for the partial product and carry (also resets the variables when the loop restarts)
            String partialResult = "";
            String carry = "0";

            //For the length of the top string
            for(int j = a.length() - 1; j >= 0; j--) {
                String tempResult = multSingleDigit(String.valueOf(b.charAt(i)), String.valueOf(a.charAt(j)), carry);

                //If there's two digits in the result
                if(tempResult.length() == 2) {
                    carry = String.valueOf(tempResult.charAt(0));
                    partialResult = tempResult.charAt(1) + partialResult;
                }
                else {
                    carry = "0";
                    partialResult = tempResult.charAt(0) + partialResult;
                }
            }

            //Add any leftover carry at the end of the calculation
            if(!carry.equals("0")) {
                partialResult = carry + partialResult;
            }

            //Shift the product to the left with the correct amount of zeroes
            int shift = b.length() - 1 - i;
            for(int k = 0; k < shift; k++) {
                partialResult = partialResult + "0";
            }
            //Add partial result to total result
            result = StrAdd(result, partialResult);
        }

        //Return final result
        return result;
    }

    /**
     * A method that returns the factorial of a string (using an iterative method).
     * First, it checks if the input is valid, and trims any leading zeroes. After, it
     * initializes a result variable set to "1", then enters a loop where the result
     * is repeatedly multiplied by the current value of the string passed in.
     * The string is then decremented by one using the predecessor method.
     * The loop continues until the string reaches "0".
     * @param a The string to get the factorial of.
     * @return The factorial as a string.
     */
    public static String StrFact(String a) {
        String result = "1";

        //While a hasn't reached 0
        while(!a.equals("0")) {
            result = StrMult(result, a);
            a = predecessor(a);
        }

        //Return final result
        return result;
    }

    /**
     * A method that handles single digit addition.
     * First, any carry passed in is added on to the first digit. If the result of the addition
     * ends up with 2 digits, the first digit of the result is taken as a tempCarry.
     * The first and second digit are then added together using a 2d array. The digits act
     * as indexes for the array, with the first being the row index, and the second
     * being the column index. If there's a carry left at the end of the addition, it's
     * prepended on to the result.
     * @param a The first digit to add.
     * @param b The second digit to add.
     * @param carry The carry from a previous calculation.
     * @return The result of the addition.
     */
    private static String addSingleDigit(String a, String b, String carry) {
        String tempCarry = "0";

        //Check if there's a carry passed in
        if(!carry.equals("0")) {
            a = additionTable[Integer.parseInt(carry)][Integer.parseInt(a)];

            //If a still has length of 2
            if(a.length() == 2) {
                tempCarry = String.valueOf(a.charAt(0));
                a = String.valueOf(a.charAt(1));
            }
        }

        //Gets the result from the 2d array
        String result = additionTable[Integer.parseInt(a)][Integer.parseInt(b)];

        //Prepends any leftover carry
        if(tempCarry.equals("1")) {
            result = "1" + result;
        }

        return result;
    }

    /**
     * A method that handles single digit multiplication.
     * First, the two digits are multiplied using a 2d array. The digits act
     * as indexes for the array, with the first being the row index, and the second
     * being the column index. Then, it calls the StrAdd method to add any carry
     * that was passed in to the result.
     * @param b The first digit to multiply.
     * @param a The second digit to multiply.
     * @param carry The carry from a previous calculation.
     * @return The result of the multiplication.
     */
    private static String multSingleDigit(String b, String a, String carry) {
        //Gets the result from the 2d array
        String result = multTable[Integer.parseInt(a)][Integer.parseInt(b)];

        //Adds on leftover carry
        if(!carry.equals("0")) {
            result = StrAdd(carry, result);
        }

        return result;
    }

    /**
     * A method that gets the predecessor of the string passed in.
     * It first gets the last digit of the string, then stores the rest
     * in another variable. If the last digit is equal to 0, a new predecessor
     * variable is initialized, which contains the rest of the string after
     * being passed into the predecessor again, and 9. Then, it checks if
     * the new predecessor is a one digit number (e.g. 09), and strips the leading zero.
     * Otherwise, the new predecessor is returned. If the last digit is not equal to 0,
     * the new last digit is taken from an array and is appended on to the rest of the string.
     * @param num The string to get a predecessor of.
     * @return The predecessor of the string.
     */
    private static String predecessor(String num) {
        //Split the string into two variables
        String lastDigit = num.substring(num.length() - 1);
        String rest = num.substring(0, num.length() - 1);

        //If the last digit is equal to 0
        if(lastDigit.equals("0")) {
            String newPred = predecessor(rest) + "9";

            //If the new predecessor is a one digit number, strip the leading zero
            if(String.valueOf(newPred.charAt(0)).equals("0") && newPred.length() > 1) {
                return newPred.substring(1);
            }

            //Else, return the new predecessor
            return newPred;
        }

        //Else, return the rest of the string with the new last digit
        return rest + numbers[Integer.parseInt(lastDigit)];
    }

    /**
     * A method that trims leading zeroes at the start to prevent the other methods
     * from doing unnecessary calculations. It enters a loop where it continuously
     * trims any zeroes at the start and stops either when 1) there's no more zeroes left
     * or 2) there's only one digit left (so it stops if there's one zero left, to prevent
     * the methods from crashing).
     * @param num The string that zeroes will be trimmed off of.
     * @return The new string without leading zeroes.
     */
    private static String trimLeadingZeroes(String num) {
        //While the length of the string is greater than 1 and the digit at the front is 0
        while(num.length() > 1 && num.charAt(0) == '0') {
            num = num.substring(1);
        }
        return num;
    }
}
