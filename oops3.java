class product{
    int id;
    String product_name;
    double price;


    product(int id1,String name1,double price1){
        this.id=id1;
        this.product_name=name1;
        this.price=price1;
    }
    //method1
    static int average_price(product[] p){
        int sum=0;
        int n=p.length;
        for(int i=0;i<p.length;i++){
            sum+=p[i].price;
        }
        return (int)sum/n;
    }
    //
    static String highest_price(product[] p){
        double max=Integer.MIN_VALUE;
        String ans="";
        for(int i=0;i<p.length;i++){
            if(p[i].price>max){
                max=p[i].price;
                ans=p[i].product_name;
            }
        }
        if(max==Integer.MIN_VALUE){
            return null;
        }
        else{ 
            return  ans;
        }
    }
}


public class oops3 {
    public static void main(String[] args) {
        
    }
}
