class Cashier {
    // 1. Declare instance variables at the class level
    private int n;
    private int discount;
    private int customerCount;
    private Map<Integer, Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {

       // int customerCount =0;

  // 2. Initialize the class variables inside the constructor
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.map = new HashMap<>();
            for(int i =0;i<products.length;i++){
                map.put(products[i],prices[i]);
            }
    }
    
    public double getBill(int[] product, int[] amount) {
                customerCount++;

        double bill=0.0;

        for(int i = 0;i<product.length;i++){
          //  map.get(i+1)
            bill +=map.get(product[i])*amount[i];
        }

        
            if(customerCount % n ==0){
                bill= bill *((100.0-discount)/100.0);
            }

        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */