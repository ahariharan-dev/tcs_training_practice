package haripractice;

public class larg {
    
    public static void main(String[]args){
        int y[]={34,234,454,65,45,23};
        int j=y[0];
        for(int i=0;i<y.length;i++){
            if(y[i]>j){
                j=y[i];
            }
        }
        System.out.println(j);
    }
}
