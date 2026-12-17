package intensive1.homework3.strategy;

public interface DeliveryStrategy {
    String getDeliveryInfo(String movie);

    double getModifyPrice();
}
