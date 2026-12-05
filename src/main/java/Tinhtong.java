public class Tinhtong {
    public int tinhtongtu1den100(int a , int b){
        if(a<1 ||b>1000||a>b){
            throw  new IllegalArgumentException("chỉ nhận các số từ 1 đến 100");
        }
        int tong=0;
        for(int i=a; i<=b;i++){
            tong= tong+i;

        }
        return tong;
    }
}
