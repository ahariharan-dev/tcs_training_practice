import java.util.Scanner;

public class anag {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("first string:");
        String g = sc.nextLine();
        System.out.println("string:");
        String j = sc.nextLine();
        int count = 0;
        for(int i=0;i<g.length();i++){
            for(int k=0;k<j.length();k++){
                if(g.charAt(i)==j.charAt(k)){
                    count++;
                    break;
                }
            } 

            

        }
        if(count==g.length() && g.length()==j.length()){
            System.out.println("anagram");
        }
        else{
            System.out.println("not anagram");
        }
    }
}
