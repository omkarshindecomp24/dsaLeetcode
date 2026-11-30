class Cashier {
 int [] prices;
 int n;
 int discount;
 int count;
 HashMap<Integer,Integer> hm;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.prices=prices;
        this.count=0;
        this.n=n;
        this.discount=discount;
        HashMap<Integer,Integer> k=new HashMap<>();
        int i=0;
        for(int x:products){
            k.put(x,prices[i]);
            i++;
        }
        this.hm=k;
    }
    
    public double getBill(int[] product, int[] amount) {
        double cost=0;
        for(int i=0;i<product.length;i++){
            cost+=hm.get(product[i])*amount[i];
        }
        count++;
        if(count%n==0)return (cost*(100-discount))/100;
        return cost;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */