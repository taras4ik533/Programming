import java.util.Objects;

public class Product {

    private final String name;
    private final double recommendedPrice;

    public Product(String name, double recommendedPrice) {
        this.name = name;
        this.recommendedPrice = recommendedPrice;
    }
    public String getName(){
        return this.name;
    }

    public double getRecommendedPrice(){
        return this.recommendedPrice;
    }

    @Override
    public String toString() {
        return name + " - Рекомендована ціна: " + recommendedPrice + " грн";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Product))
            return false;
        Product other = (Product) obj;
        return (this.name.equals(other.name));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}