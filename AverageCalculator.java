public class AverageCalculator {

    
    public double calculateAverage(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("At least one number is required to calculate an average.");
        }

        double sum = 0.0;
        for (double num : numbers) {
            sum += num;
        }

        return sum / numbers.length;
    }
}