package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

    // -----------------------------------------------------------------------
    // Identity tests 
    // -----------------------------------------------------------------------

    @Test
    public void testStudentIdentity() {
        String studentId = "s225520039";          
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Siyumika Sandanee Samarasekara Pulhiri Herathge";
        Assert.assertNotNull("Student name is null", studentName);
    }

    // -----------------------------------------------------------------------
    // isEven tests
    // -----------------------------------------------------------------------

    @Test
    public void testIsEvenWithEvenNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(4));
    }

    @Test
    public void testIsEvenWithOddNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(3));
    }

    @Test
    public void testIsEvenWithZero() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(0));
    }

    @Test
    public void testIsEvenWithNegativeEven() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(-2));
    }

    @Test
    public void testIsEvenWithNegativeOdd() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(-3));
    }

    // -----------------------------------------------------------------------
    // isPrime tests
    // -----------------------------------------------------------------------

    @Test
    public void testIsPrimeWithOne() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(1));
    }

    @Test
    public void testIsPrimeWithPrimeNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(7));
    }

    @Test
    public void testIsPrimeWithEvenNonPrime() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
    }

    @Test
    public void testIsPrimeWithTwo() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(2));
    }

    // -----------------------------------------------------------------------
    // weatherAdvice - CANCEL tests
    // -----------------------------------------------------------------------

    @Test
    public void testCancelWeatherAdvice() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
    }

    @Test
    public void testCancelDueToHighRainfall() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0.0, 6.1));
    }

    @Test
    public void testCancelDueToCombinedWindAndRain() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
    }

    // -----------------------------------------------------------------------
    // weatherAdvice - WARN tests
    // -----------------------------------------------------------------------

    @Test
    public void testWarnDueToHighWindSpeed() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(46.0, 0.0));
    }

    @Test
    public void testWarnDueToHighPrecipitation() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(0.0, 4.1));
    }

    // -----------------------------------------------------------------------
    // weatherAdvice - ALL CLEAR tests
    // -----------------------------------------------------------------------

    @Test
    public void testAllClearWeatherAdvice() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10.0, 1.0));
    }

    @Test
    public void testAllClearAtExactThresholds() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(45.0, 4.0));
    }

    @Test
    public void testAllClearZeroValues() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(0.0, 0.0));
    }

    // -----------------------------------------------------------------------
    // weatherAdvice - Exception tests
    // -----------------------------------------------------------------------

    @Test(expected = IllegalArgumentException.class)
    public void testWeatherAdviceNegativeWindSpeed() {
        WeatherAndMathUtils.weatherAdvice(-1.0, 0.0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testWeatherAdviceNegativePrecipitation() {
        WeatherAndMathUtils.weatherAdvice(0.0, -1.0);
    }
}