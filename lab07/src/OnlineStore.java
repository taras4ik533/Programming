import java.util.*;

public class OnlineStore implements Comparable<OnlineStore>{

    private final String shopName;
    private final Set<ProductOffer> offers;

    public OnlineStore(String shopName){
        this.shopName = shopName;
        this.offers = new TreeSet<>(new ProductOfferComparator());
    }

    public void addProduct(Product product, double price){
        ProductOffer productOffer = new ProductOffer(product, price);
        offers.add(productOffer);
    }

    public Double getPrice(Product product){
        for (ProductOffer item: offers) {
            if (item.getProduct().compareTo(product) == 0)
                return item.getPrice();
        }
        return null;
    }

    public String getShopName(){
        return this.shopName;
    }

    public Set<ProductOffer> getOffers(){
        return this.offers;
    }

    @Override
    public int compareTo(OnlineStore other) {
        return this.shopName.compareToIgnoreCase(other.shopName);
    }
}
