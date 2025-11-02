package Utils;

import com.github.javafaker.Faker;

import java.util.Random;

import static java.lang.Math.round;

public class generateTestData {

   static Faker faker = new Faker();
   static Random random = new Random();

    public static String externalID =faker.letterify("WeatherEXT-") + faker.number().digits(4);
    public static String Name=faker.address().cityName() + "-St";
    public static String UpdatedName=faker.address().cityName() + "-St";
    public static double latitude = Double.parseDouble(faker.address().latitude());
    public static double roundedLatitude = Math.round(latitude * 100.0) / 100.0;
    public static double longitude = Double.parseDouble(faker.address().longitude());
    public static double roundedLongitude = Math.round(longitude * 100.0) / 100.0;
    public static double altitude = 90 + (200 + 90) * random.nextDouble();
    public static int altitude100s = Math.toIntExact(round(altitude / 100) * 100);

}
