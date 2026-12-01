import java.util.Objects;

public class ProductOffer {

    private Product product;
    private double price;

    public ProductOffer(Product product, double price) {
        this.product = product;
        this.price = price;
    }

    public Product getProduct(){
        return this.product;
    }
    public double getPrice(){
        return this.price;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof ProductOffer))
            return false;
        ProductOffer other = (ProductOffer) obj;
        return (this.getProduct().equals(other.getProduct()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(product);
    }
}
