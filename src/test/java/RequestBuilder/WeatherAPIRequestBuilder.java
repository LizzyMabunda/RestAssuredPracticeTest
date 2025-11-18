package RequestBuilder;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.restassured.response.Response;
import org.json.simple.JSONObject;

import static Common.BasePaths.*;
import static PayloadBuilder.WeatherAPIPayloadBuilder.*;
import static Utils.generateTestData.*;
import static io.restassured.RestAssured.given;

public class WeatherAPIRequestBuilder {

    public static String stationId;

    public static Response registerStBlankExternalIDResponse(String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStBlankExternalIDPayload(Name, roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }

    public static Response registerStBlankNameResponse(String externalID, double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStBlankNamePayload(externalID, roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }

    public static Response registerStBlankExternalIDAndNameResponse(double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStBlankExternalIDAndNamePayload(roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }

    public static Response registerStationWithoutLatitudeResponse(String externalID, String Name, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationWithoutLatitudePayload(externalID, Name, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStationWithoutLongitudeResponse(String externalID, String Name, double roundedLatitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationWithoutLongitudePayload(externalID, Name, roundedLatitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStationWithoutAPIPKeyResponse(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                //.queryParam("appid", blankapiKey) // No API key provided
                .contentType("application/json")
                .body(registerStationWithoutAPIPKeyPayload(externalID, Name, roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStationWithInvalidAPIPKeyResponse(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        //String invalidApiKey = "invalid_api_key_12345";
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", invalidApiKey) // Invalid API key provided
                .contentType("application/json")
                .body(registerStationWithoutAPIPKeyPayload(externalID, Name, roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStationWithExistingExternalIDResponse(String existingExternalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationPayload(existingExternalID, Name, roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStBlankSpaceExternalIDAndNameResponse(double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStBlankSpaceExternalIDAndNamePayload(roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }

    public static Response registerStationWithInvalidLatitudeResponse(String externalID, String Name, double invalidLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationWithInvalidLatitudePayload(externalID, Name, invalidLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStationWithInvalidLongitudeResponse(String externalID, String Name, double roundedLatitude, double invalidLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationWithInvalidLongitudePayload(externalID, Name, roundedLatitude, invalidLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }
    public static Response registerStationWithStringLatitudeResponse(String externalID, String Name, String stringLatitude, double roundedLongitude, int altitude100s) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationWithStringLatitudePayload(externalID, Name, stringLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
    }

    public static Response registerStationResponse(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        Response response = given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(registerStationPayload(externalID, Name, roundedLatitude, roundedLongitude, altitude100s))
                .log().all()
                .post(); // NO .then()
        stationId = response.jsonPath().getString("ID");
        return response;
    }

    public static Response getRegisteredStationsResponse() {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .header("Accept", "application/json")
                .log().all()
                .get(); // NO .then()
    }

    public static Response updateStationResponse(String Name, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations/" + stationId)
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(updateStationPayload(Name, roundedLatitude, roundedLongitude, altitude100s, externalID))
                .log().all()
                .put(); // NO .then()
    }

    public static Response updateNonExistingStationResponse(String Name, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        String nonExistingId = "69037511cbd4230001c";
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations/" + nonExistingId)
                .queryParam("appid", apiKey)
                .contentType("application/json")
                .body(updateStationPayload(Name, roundedLatitude, roundedLongitude, altitude100s, externalID))
                .log().all()
                .put(); // NO .then()
    }

    public static Response deleteStationResponse() {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations/" + stationId)
                .queryParam("appid", apiKey)
                .header("Accept", "application/json")
                .log().all()
                .delete(); // NO .then()
    }

    public static Response confirmDeletionResponse() {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .header("Accept", "application/json")
                .log().all()
                .get(); // NO .then()
    }

    public static Response deleteNonExistingStationResponse() {
        String nonExistingId = "69037511cbd4230001c";
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations/" + nonExistingId)
                .queryParam("appid", apiKey)
                .header("Accept", "application/json")
                .log().all()
                .delete(); // NO .then()
    }
}