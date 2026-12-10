package Tuesday;

import java.util.Scanner;

public class LinearString2 {
    static boolean searchLetter(String text, char target){
        for(int i=0;i<text.length();i++){
            if(text.charAt(i)==target){
                System.out.println("Target found at index " + i);
                return true;
            }
        }
        System.out.println("Target not found");
        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String text = sc.nextLine();
        char target = sc.nextLine().charAt(0);
        System.out.println(searchLetter(text,target));


    }
}
