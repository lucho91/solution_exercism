public class JedliksToyCar {
    private int distanceDisplayVal = 0;
    private int bateryDisplayVal = 100;
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        return "Driven " + this.distanceDisplayVal + " meters";
    }

    public String batteryDisplay() {
        return this.bateryDisplayVal > 0 ? "Battery at " + this.bateryDisplayVal + "%" : "Battery empty";
    }

    public void drive() {
         if (this.bateryDisplayVal > 0) {
             this.distanceDisplayVal += 20;
             this.bateryDisplayVal--;
         } else {
             this.batteryDisplay();
         }
    }
}
