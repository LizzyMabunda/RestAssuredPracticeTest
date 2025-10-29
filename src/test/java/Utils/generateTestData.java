package Utils;

import com.github.javafaker.Faker;

public class generateTestData {

   static Faker faker = new Faker();

    public static String externalID =faker.letterify("WeatherEXT-") + faker.number().digits(4);
    public static String Name=faker.address().cityName() + " Weather Station";
    //public static String email = firstName+"."+lastName + "@gmail.com";

   public static String newFirstName=faker.name().firstName();
   public static String newLastName=faker.name().lastName();
   public static String fullName = newFirstName + " " + newLastName;

    public static String password =faker.internet().password(8, 16, true, true, true);

   // @Test public void generateData() {
   // System.out.println(fullName);}
}
