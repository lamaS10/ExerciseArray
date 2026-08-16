import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);

        //  Q1
        int[] numbers={50,-20,0,30,40,60,10};
        int lengthNumbers=numbers.length-1;
        if (numbers[0]==numbers[lengthNumbers]){
            System.out.println("true");
        }else {
            System.out.println("false");
        }

        //Q2
        System.out.println("-----------------------------------------------------------");

        int[] numbers2={1,4,17,7,25,3,100};
        int sum=0;
        ArrayList<Integer> greaterNumber=new ArrayList<>();

        for (int i=0;i<numbers2.length;i++){
            sum+=numbers2[i];
        }
        double avarge=sum/numbers2.length;
        for (int i=0;i<numbers2.length;i++){
            if(numbers2[i]>avarge){
                greaterNumber.add(numbers2[i]);
            }
        }
        System.out.println("The avarge of the aid Array is: "+avarge+" ,The numbers in the said array that are greater than the average are: "+greaterNumber);

        //Q3
        System.out.println("-----------------------------------------------------------");
        int[] numbers3={20,30,40};
        int largnum=0;
        int size=numbers3.length-1;
        if(numbers3[0]>numbers3[size]){
            System.out.println("tha larger number is: "+numbers3[0]);
        }else {
            System.out.println("tha larger number is: "+numbers3[size]);
        }

        //Q4
        System.out.println("-----------------------------------------------------------");
        System.out.print("How many number do yoy want to enter: ");
           int countNumber1=input.nextInt();

        int[] numbers4=new int[countNumber1];
        //input to the array
        for (int i =0;i<numbers4.length;i++){
            System.out.print("Please enter number: ");
            numbers4[i]=input.nextInt();
        }
        // create new array
        int[] newNumbers4 = new int[numbers4.length];

        //swap the first with the last
        for (int i = 0; i < numbers4.length; i++) {

            if (i == 0) {
                newNumbers4[i] = numbers4[numbers4.length - 1];
            } else if (i == numbers4.length - 1) {
                newNumbers4[i] = numbers4[0];
            } else {
                newNumbers4[i] = numbers4[i];
            }
        }

        for (int num:newNumbers4){
            System.out.println(num);
        }

        //Q5
        System.out.println("-----------------------------------------------------------");
        System.out.print("How many number want to enter: ");
        int countNumber=input.nextInt();

        ArrayList<Integer> numbers5=new ArrayList<>();
        ArrayList<Integer> newnumbers5=new ArrayList<>();

        //input the first array
        for (int i=0;i<countNumber;i++){
            System.out.print("enter number: ");
            int enterNumber=input.nextInt();
            numbers5.add(enterNumber);
        }

        //if odd add to the new array
        for (int i =0;i<numbers5.size();i++){
            if(numbers5.get(i)%2!=0){
                newnumbers5.add(numbers5.get(i));
            }
        }
        //if the number is even add to new array
        for (int i =0;i<numbers5.size();i++){
            if(numbers5.get(i)%2==0){
                newnumbers5.add(numbers5.get(i));
            }
        }

        System.out.println("the old array: "+numbers5);
        System.out.println("the new array: "+newnumbers5);


        //Q6
        System.out.println("-----------------------------------------------------------");
        ArrayList<Integer> numbers6=new ArrayList<>();
        ArrayList<Integer> comperNumber=new ArrayList<>();
        //the first Array input
        System.out.print("How many number want to enter for first array: ");
        int countNumber3=input.nextInt();
        for (int i=0;i<countNumber3;i++){
            System.out.print("enter number: ");
            int enterNumber=input.nextInt();
            numbers6.add(enterNumber);
        }

        //second array input
        System.out.print("How many number want to enter for second array: ");
        int countNumber2=input.nextInt();
        for (int i=0;i<countNumber2;i++){
            System.out.print("enter number: ");
            int enterNumber=input.nextInt();
            comperNumber.add(enterNumber);
        }

        //compare two array
        if (numbers6.equals(comperNumber)){
            System.out.print("are two array equal? True");
        }else {
            System.out.print("are two array equal? False");
        }

    }
}