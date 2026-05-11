package ui;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Main {
    private static ArrayList<Integer> number1= new ArrayList<>();
    private static ArrayList<Integer> number2=new ArrayList<>();
    private static ArrayList<Integer> result=new ArrayList<>();
    private static Random random= new Random();
    private static Scanner sc= new Scanner(System.in);
    public static void main(String[] args) {

        int n= sc.nextInt();
        int m= sc.nextInt();



    }

    public static int addint() {
        int result=random.nextInt(1,106);
        return result;

    }

    public static String printArrayList(ArrayList<Integer> arrayList) {
        String msg="";
        for (Integer number : arrayList) {
            msg+=number+" ";
        }
        return msg;
    }
}