package Tests;

import Utils.generateTestData;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;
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

    // --- 1. Register new station ---
    @Description("As a user i want to be able to register a station to weather API")
    public void registerNewStationTests() {
        registerStationResponse(externalID, Name, roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(create_success_status_code).
                body("ID", notNullValue()).
                body("external_id", equalTo(externalID)).
                body("name", equalTo(Name)).
                body("latitude", equalTo((float) roundedLatitude)).
                body("longitude", equalTo((float) roundedLongitude)).
                body("altitude", equalTo(altitude100s));
    }

    // --- 2. Register with blank ExternalID ---
    @Description("As a user i want to assert that when register a station with blank ExternalID to weather API error message is displayed")
    @Test(dependsOnMethods = "registerNewStationTests")
    //@Test
    public void registerStBlankExternalIDTests() {
        registerStBlankExternalIDResponse(Name, roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("message", equalTo("Bad external id")).
                body("code", equalTo(400001));

    }

    // --- 3. Register with blank Name ---
    @Description("As a user i want to assert that when register a station with blank name to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStBlankExternalIDTests")
    // @Test
    public void registerStBlankNameTests() {
        registerStBlankNameResponse(externalID, roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("Bad or zero length station name"));

    }

    // --- 4. Register with blank ExternalID and Name ---
    @Description("As a user i want to assert that when register a station with blank ExternalID and Name to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStBlankNameTests")
    public void registerStBlankExternalIDAndNameTests() {
        registerStBlankExternalIDAndNameResponse(roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("Bad external id"));

    }

    // --- 5. Register station without latitude ---
    @Description("As a user i want to assert that when register a station without latitude to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStBlankExternalIDAndNameTests")
    public void registerStationWithoutLatitudeTests() {
        registerStationWithoutLatitudeResponse(externalID, Name, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("unmarshal type error: expected=float64, got=string, offset=30"));

    }

    @Description("As a user i want to assert that when register a station without API Key to weather API error message is displayed")
    @Test(dependsOnMethods = "deleteNonExistingStationTests")
    public void registerStationWithoutAPIPKeyTests() {
        RestAssured.defaultParser = Parser.JSON;
        registerStationWithoutAPIPKeyResponse(externalID, Name, roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(Unauthorised_status_code).
                body("cod", equalTo(401)).
                body("message", equalTo("Invalid API key. Please see https://openweathermap.org/faq#error401 for more info."));
    }

    @Description("As a user i want to assert that when register a station with invalid API Key to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStationWithoutAPIPKeyTests")
    public void registerStationWithInvalidAPIPKeyTests() {
        registerStationWithInvalidAPIPKeyResponse(externalID, Name, roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(Unauthorised_status_code).
                body("cod", equalTo(401)).
                body("message", equalTo("Invalid API key. Please see https://openweathermap.org/faq#error401 for more info."));

    }
    @Test(dependsOnMethods = "registerStationWithInvalidAPIPKeyTests")
    public void registerStationWithoutLongitudeTests() {
        registerStationWithoutLongitudeResponse(externalID, Name, roundedLatitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", equalTo(400001)).
                body("message", notNullValue());

    }
    @Test(dependsOnMethods = "registerStationWithoutLongitudeTests")
    public void registerStationWithInvalidLatitudeTests() {
        registerStationWithInvalidLatitudeResponse(externalID, Name, invalidLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", equalTo(400001)).
                body("message", equalTo("Station latitude should be in (-90:90)"));

    }
    @Test(dependsOnMethods = "registerStationWithInvalidLatitudeTests")
    public void registerStationWithInvalidLongitudeTests() {
        registerStationWithInvalidLongitudeResponse(externalID, Name, roundedLatitude, invalidLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", equalTo(400001)).
                body("message", equalTo("Station longitude should be in (-180:180)"));

    }
    // --- 5. Register with string Latitude ---
    @Test(dependsOnMethods = "registerStationWithInvalidLongitudeTests")
    public void registerStationWithStringLatitudeTests() {
        registerStationWithStringLatitudeResponse(externalID, Name, stringLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("unmarshal type error: expected=float64, got=string, offset=41"));

    }
    // --- 6. Register with existing ExternalID ---
    @Description("As a user i want to assert that when register a station with existing ExternalID to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStationWithStringLatitudeTests")
    public void registerStationWithExistingExternalIDTests() {
        registerStationWithExistingExternalIDResponse(existingExternalID, Name, roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("External ID already exists"));
    }

    @Description("As a user i want to assert that when register a station with blank ExternalID and Name to weather API error message is displayed")
    @Test(dependsOnMethods = "registerStationWithExistingExternalIDTests")
    public void registerStBlankSpaceExternalIDAndNameTests() {
        registerStBlankSpaceExternalIDAndNameResponse(roundedLatitude, roundedLongitude, altitude100s).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("Bad external id"));
    }

    // --- 6. Get registered stations ---
    @Description("As a user i want to be able to retrieve all registered station at weather API")
    @Test(dependsOnMethods = "registerStationWithoutLatitudeTests")
    public void getRegisteredStationsTests() {
        getRegisteredStationsResponse().
                then().
                log().all().
                assertThat().
                statusCode(success_status_code).
                body("stations.size()", greaterThan(0));
    }

    // --- 7. Update registered station ---
    @Description("As a user i want to be able to update a registered station at weather API")
    @Test(dependsOnMethods = "getRegisteredStationsTests")
    public void updateRegisteredStationTests() {
        updateStationResponse(UpdatedName, roundedLatitude, roundedLongitude, altitude100s, externalID).
                then().
                log().all().
                assertThat().
                statusCode(success_status_code).
                body("id", notNullValue()).
                body("external_id", equalTo(externalID)).
                body("name", equalTo(UpdatedName)).
                body("latitude", equalTo((float) roundedLatitude)).
                body("longitude", equalTo((float) roundedLongitude)).
                body("altitude", equalTo(altitude100s));
    }

    // --- 8. Update non-existing station ---
    @Description("As a user i want to assert that when update non existing station on weather API error message is displayed")
    @Test(dependsOnMethods = "updateRegisteredStationTests")
    public void updateNonExistingStationTest() {
        RestAssured.defaultParser = Parser.JSON;
        updateNonExistingStationResponse(UpdatedName, roundedLatitude, roundedLongitude, altitude100s, externalID).
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("code", notNullValue()).
                body("message", equalTo("Station id not valid"));
    }

    // --- 9. Delete registered station ---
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

    // --- 10. Confirm deletion ---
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

    // --- 11. Delete non-existing station ---
    @Description("As a user i want to be able to delete a non-existing station at weather API")
    @Test(dependsOnMethods = "confirmDeletionOfRegisteredStationTests")
    //@Test
    public void deleteNonExistingStationTests() {
        RestAssured.defaultParser = Parser.JSON;
        deleteNonExistingStationResponse().
                then().
                log().all().
                assertThat().
                statusCode(bad_request_status_code).
                body("message", equalTo("Station id not valid")).
                body("code", equalTo(400002));
    }

}