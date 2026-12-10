package Tuesday;

public class LinearString {
    static void main() {
        String [] text = {"E", "E", "A", "I", "R"};
        char target = 'A';
        //text = text.toLowerCase();

        for(int i = 0; i < text.length; i++){
            if(text[i].equals(target)){
                System.out.println("Target found at index " + i);
                System.out.println(i);
            }
        }
    }
}
