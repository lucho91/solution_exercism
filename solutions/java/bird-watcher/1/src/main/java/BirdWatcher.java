
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int[] lastBirdsPerDay = { 0, 2, 5, 3, 7, 8, 4 };
        return lastBirdsPerDay;
    }

    public int getToday() {
        int length = this.birdsPerDay.length;
        return this.birdsPerDay[length - 1];
    }

    public void incrementTodaysCount() {
        int length = this.birdsPerDay.length;
        this.birdsPerDay[length - 1]++;
    }

    public boolean hasDayWithoutBirds() {
        int length = this.birdsPerDay.length;
        for (int i = 0; i < length; i++) {
            if (this.birdsPerDay[i] == 0) return true;
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int result = 0;
        numberOfDays = numberOfDays > 7 ? 7 : numberOfDays;
        for (int i = 0; i < numberOfDays; i++) {
            result += this.birdsPerDay[i];
        }
        return result;
    }

    public int getBusyDays() {
        int length = this.birdsPerDay.length;
        int result = 0;
        for (int i = 0; i < length; i++) {
            if (this.birdsPerDay[i] >= 5) result ++;
        }
        return result;
    }
}
