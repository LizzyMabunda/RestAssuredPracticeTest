package Tests;

import Utils.generateTestData;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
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
    @Description("As a user i want to assert that when register a station with blank ExternalID to weather API error message is displayed")
    @Test(dependsOnMethods = "registerNewStationTests")
   // @Test
    public void registerStBlankExternalIDTests() {
        registerStBlankExternalIDResponse(Name,roundedLatitude,roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(create_success_status_code).
                body("ID",notNullValue()).
                body("external_id",equalTo(" ")).
                body("name",equalTo(Name)).
                body("latitude",equalTo((float) roundedLatitude)).
                body("longitude",equalTo((float) roundedLongitude)).
                body("altitude",equalTo(altitude100s));

    }
    @Description("As a user i want to assert that when register a station with blank name to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStBlankExternalIDTests")
   // @Test
    public void registerStBlankNameTests() {
        registerStBlankNameResponse(externalID,roundedLatitude,roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code",notNullValue()).
                //body("external_id",equalTo(externalID)).
                body("message",equalTo("Bad or zero length station name"));
                //body("latitude",equalTo((float) roundedLatitude)).
                //body("longitude",equalTo((float) roundedLongitude)).
                //body("altitude",equalTo(altitude100s));
    }
    @Description("As a user i want to assert that when register a station with blank ExternalID and Name to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStBlankNameTests")
    public void registerStBlankExternalIDAndNameTests() {
        registerStBlankExternalIDAndNameResponse(roundedLatitude,roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code",notNullValue()).
                body("message",equalTo("Bad external id"));

    }
    @Description("As a user i want to assert that when register a station without latitude to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStBlankExternalIDAndNameTests")
    public void registerStationWithoutLatitudeTests() {
        registerStationWithoutLatitudeResponse(externalID,Name,roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code",notNullValue()).
                body("message",equalTo("unmarshal type error: expected=float64, got=string, offset=30"));

    }
    //Get newly registered Stations Test
    @Description("As a user i want to be able to retrieve all registered station at weather API")
    @Test(dependsOnMethods = "registerStationWithoutLatitudeTests")
   public void getRegisteredStationsTests() {
        getRegisteredStationsResponse().
                then().
                log().all().
                assertThat().
                statusCode(success_status_code).
                body("stations.size()",greaterThan(0));
    }
    @Description("As a user i want to be able to update a registered station at weather API")
    @Test(dependsOnMethods = "getRegisteredStationsTests")
    public void updateRegisteredStationTests() {
        updateStationResponse(UpdatedName,roundedLatitude,roundedLongitude, altitude100s,externalID).
                then().
                log().all().
                assertThat().
                statusCode(success_status_code).
                body("id",notNullValue()).
                body("external_id",equalTo(externalID)).
                body("name",equalTo(UpdatedName)).
                body("latitude",equalTo((float) roundedLatitude)).
                body("longitude",equalTo((float) roundedLongitude)).
                body("altitude",equalTo(altitude100s));
    }
    @Description("As a user i want to assert that when update non existing station on weather API error message is displayed")
    @Test(dependsOnMethods = "updateRegisteredStationTests")
    public void updateNonExistingStationTest() {
       // RestAssured.defaultParser = Parser.JSON;
        updateNonExistingStationResponse(UpdatedName,roundedLatitude,roundedLongitude, altitude100s,externalID).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code",notNullValue()).
                body("message",equalTo("Station id not valid"));
    }
    @Description("As a user i want to be able to delete a registered station at weather API")
    @Test(dependsOnMethods = "updateNonExistingStationTest")
    //@Test
    public void deleteRegisteredStationTests() {
        deleteStationResponse().
                then().
                log().all().
                assertThat().
                statusCode(Delete_success_status_code);
    }
    @Description("As a user i want to be able to confirm deletion of a registered station at weather API")
    @Test(dependsOnMethods = "deleteRegisteredStationTests")
   // @Test
    public void confirmDeletionOfRegisteredStationTests() {
        RestAssured.defaultParser = Parser.HTML;
        confirmDeletionResponse().
                then().
                log().all().
                assertThat().
                statusCode(success_status_code).
                //body("id", hasItem(stationId));
                body("ID", not(hasItem(stationId)));

    }
    @Description("As a user i want to be able to delete a non-existing station at weather API")
   @Test(dependsOnMethods = "confirmDeletionOfRegisteredStationTests")
    //@Test
    public void deleteNonExistingStationTests() {
        deleteNonExistingStationResponse().
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code",notNullValue());
                //body("message",equalTo("Station id not valid"));
    }

}
