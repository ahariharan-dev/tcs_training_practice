package haripractice;

public class secondlarge {
    public static void main(String[] args) {
        int k[]={34,52,64,25,75,86,98};
        int sm=99999;
        int secm=99999;
        for(int i=0;i<k.length;i++){
            if(k[i]<sm){
                secm=sm;
                sm=k[i];
            }
        }
        System.out.println(sm);
        System.out.println(secm);
    }
}
