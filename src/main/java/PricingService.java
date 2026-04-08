public class PricingService {

    private static final double BASE_FARE = 50.0;
    private static final double RATE_PER_KM = 10.0;

    public double calculateFare(double distance, boolean isPeakHour, int demandLevel) {

        double surgeMultiplier = getSurgeMultiplier(isPeakHour, demandLevel);

        return BASE_FARE + (distance * RATE_PER_KM * surgeMultiplier);
    }

    public double getSurgeMultiplier(boolean isPeakHour, int demandLevel) {

        double surge = 1.0;

        if (isPeakHour) {
            surge += 0.5; 
        }

        if (demandLevel > 5) {
            surge += 0.5;
        }

        return surge;
    }
}