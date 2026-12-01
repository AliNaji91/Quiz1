import java.util.Scanner;
public class Quez1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

//       1. Write a Java program that accept three numbers from the user and print the largest number .
        System.out.println("Question 1");
        System.out.println("Enter any three number:");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();
        if (num1>num2&&num1>num3){
            System.out.println("The largest number is "+num1);
        } else if (num2>num1&&num2>num3) {
            System.out.println("The largest number is "+num2);
        }
        else{
            System.out.println("The largest number is "+num3);
        }

//        2. Write a Java program that accept a String and a number from the user,
//        then print the character at the given index( the number) .
        System.out.println("\n Question 2");
        System.out.println("Enter any string:");
        String clean = input.nextLine();
        String str = input.nextLine();
        System.out.println("Enter number index:");
        int ind = input.nextInt();
        while (ind>str.length()-1){
            System.out.println("Sorry The index largest the string, Enter another number:");
            ind = input.nextInt();
        }
        System.out.println(str.charAt(ind));


//       3.  Write a Java program that allows the user to enter numbers repeatedly until they choose to stop
//                , then displays the total sum of all entered numbers.
        System.out.println("\nQuestion 3");
        System.out.println("Enter any number or 0 to Stop:");
        int inum = input.nextInt();
        int sum = 0;
        while (inum!=0){
            sum = sum+inum;
            inum = input.nextInt();
        }
        System.out.println("The total sum ="+sum);


//       4. Write a Java program to determine whether each number in a given array is positive or negative.
        System.out.println("\n Question 4");
        int[] arr1 = {10,-21,30,31,-25};

        for (int ar : arr1){
        if (ar>0){
            System.out.println(ar+" is positive number");
        }else if(ar<0){
            System.out.println(ar+" is negative number");
        }else {
            System.out.println(ar+" is Zero");
        }
        }

//        5. Write a Java program to find the shortest word in a given array of strings.
        System.out.println("\nQuestion 5");
        String[] arr2 = {"Tuwaiq","Bootcamp", "Student", "JAVA"};
        String shor = arr2[0];
        for (String ar2 :arr2){
            if(ar2.length()<shor.length()){
                shor = ar2;
            }
        }
        System.out.println("The Shortest word is "+shor);
    }

}
