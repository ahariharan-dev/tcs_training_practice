package haripractice;

public class small {
    public static void main(String[] args) {
        int j[]={341,53,634,76,235,52,634};
        int k=j[0];
        for(int i=0;i<j.length;i++){
            if(j[i]<k){
                k=j[i];
            }
        }
        System.out.println(k);
    }
}
