public class SalaryCalculator {
    private double salarioBase = 1000.0;
    public double salaryMultiplier(int daysSkipped) {
        return daysSkipped  < 5 ? 1.0 : 0.85;
    }

    public int bonusMultiplier(int productsSold) {
        return productsSold < 20 ? 10 : 13;
    }

    public double bonusForProductsSold(int productsSold) {
        return productsSold * this.bonusMultiplier(productsSold);
    }

    public double finalSalary(int daysSkipped, int productsSold) {
        double result = this.salarioBase * this.salaryMultiplier(daysSkipped) + this.bonusForProductsSold(productsSold);
        return result > 2000 ? 2000.00 : result;
    } 
}
