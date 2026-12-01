public class CarsAssemble {

    public double productionRatePerHour(int speed) {
        double tasa = 1;
        if (speed >= 1 && speed <= 4) {
            tasa = 1;
        } else if (speed > 4 && speed <= 8) {
            tasa = 0.9;
        } else if (speed == 9) {
            tasa = 0.8;
        } else {
            tasa = 0.77;
        }
        return speed * 221 * tasa;
    }

    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed) / 60);
    }
}
