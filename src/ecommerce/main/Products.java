package p1;

interface ProductService {
    boolean viewProducts();
    boolean addToCart(int quantity);
    boolean removeFromCart(int quantity);
}

public class Products implements ProductService {

    private final int minimumQuantity = 0;

    @Override
    public boolean viewProducts() {
        return true;
    }
    @Override
    public boolean addToCart(int quantity) {
        return isValidQuantity(quantity);
    }
    @Override
    public boolean removeFromCart(int quantity) {
        return isValidQuantity(quantity);
    }
    private boolean isValidQuantity(int quantity) {
        return quantity > minimumQuantity;
    }
}
