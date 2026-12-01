import java.util.Comparator;

public class ProductOfferComparator implements Comparator<ProductOffer>{

    @Override
    public int compare(ProductOffer o1, ProductOffer o2) {
        return o1.getProduct().compareTo(o2.getProduct());
    }
}
