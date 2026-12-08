package Methods;

public class VarArgsChallenge {
    //Finding max value
    static int max(int ...A){
        if(A.length==0) return Integer.MAX_VALUE;
        else{
            int max=0;
            for(int x:A){
                if(x>max){
                    max=x;
                }
            }return max;
        }
    }
//Sum of all elements
    static int sum(int ...A){
        int sum=0;
        for(int x:A){
            sum+=x;
        }return sum;
    }
    //Calculating Discount
    static int discount(int ...A){
        int discount=0;
        int sum=0;
        for(int x:A){
            sum+=x;
        }
        if(sum==0) return 0;
        else if(sum>0 && sum<=500){
            discount=(sum/100)*10;

        }
        else if(sum>500 && sum<=1000){
            discount=(sum/100)*15;

        }
        else if(sum>1000){
            discount=(sum/100)*20;
        }
        return discount;
    }
    public static void main(String[] args){
        System.out.println(max());
        System.out.println(max(3,6,9));
        System.out.println(sum(1,2,39,8,7));
        System.out.println(discount(500,500,500));
    }
}
