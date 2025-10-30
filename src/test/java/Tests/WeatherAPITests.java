package Tests;

import Utils.generateTestData;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.testng.annotations.Test;

import static Common.commonTestData.*;
import static RequestBuilder.WeatherAPIRequestBuilder.*;
import static Utils.generateTestData.*;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.equalTo;

@Test
@Feature("NWeather API")
@Story("Register Station")
public class WeatherAPITests {

    //Registration Test
    @Description("As a user i want to be able to register a station to weather API")

    public void registerNewStationTests() {
        registerStationResponse(externalID,Name,roundedLatitude,roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(create_success_status_code).
                body("ID",notNullValue()).
                body("external_id",equalTo(externalID)).
                body("name",equalTo(Name)).
                body("latitude",equalTo((float) roundedLatitude)).
                body("longitude",equalTo((float) roundedLongitude)).
                body("altitude",equalTo(altitude100s));
    }
    //Get newly registered Stations Test
    //@Description("As a user i want to be able to retrieve all registered station at weather API")
    //@Test(dependsOnMethods = "registerNewStationTests")
   // public void getRegisteredStationsTests() {
        //getRegisteredStationsResponse().
              // then().
              //  log().all().
               //assertThat().
               // statusCode(success_status_code).
               // body("stations.size()",greaterThan(0));
    //}
    @Description("As a user i want to be able to update a registered station at weather API")
    @Test(dependsOnMethods = "registerNewStationTests")
    public void updateRegisteredStationTests() {
        updateStationResponse(Name,roundedLatitude,roundedLongitude, altitude100s,externalID).
                then().
                log().all().
                assertThat().
                statusCode(success_status_code).
                body("id",notNullValue()).
                body("external_id",equalTo(externalID)).
                body("name",equalTo(Name)).
                body("latitude",equalTo((float) roundedLatitude)).
                body("longitude",equalTo((float) roundedLongitude)).
                body("altitude",equalTo(altitude100s));
    }

}
