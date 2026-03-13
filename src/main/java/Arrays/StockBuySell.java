package Arrays;

public class StockBuySell {
    static int stockBuySell(int[] stock) {
       int n=stock.length;
       int max_price=0;
       int curr_price=stock[0];
       for(int i=0;i<n;i++) {

          if(stock[i]<curr_price) {
              curr_price=stock[i];
          }
          max_price=Math.max(stock[i]-curr_price,max_price);
       }
       return max_price;
    }
    public static void main(String[] args) {
        int prices[]={7,8,5,1,2,40};
        int ans=stockBuySell(prices);
        System.out.println(ans);
    }
}
