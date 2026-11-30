class Cashier {
    private Map<Integer, Integer> productPrice;
    private int discount;
    private int currentCustomer;
    private int n;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.currentCustomer = 0;
        this.productPrice = new HashMap<>();

        for(int i = 0; i < products.length; i++) {
            productPrice.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for(int i = 0; i < product.length; i++) {
            bill += (double) productPrice.get(product[i]) * amount[i];
        }

        currentCustomer++;
        if(currentCustomer == n) {
            currentCustomer = 0;
            double dis = (((double) 100 - discount)/100);
            return bill * dis;
        } else {
            return bill;
        }
    }   
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */