package RequestBuilder;

import com.auth0.jwt.JWT;
import com.auth0.jwt.interfaces.DecodedJWT;
import io.restassured.response.Response;
import org.json.simple.JSONObject;

import static Common.BasePaths.*;
import static PayloadBuilder.WeatherAPIPayloadBuilder.*;
import static io.restassured.RestAssured.given;

public class WeatherAPIRequestBuilder {
    static String apiKey = "999dd2f00480836cdfa53b4a11318e0a";
   public static String stationId;
   //public static String

    public static Response registerStBlankExternalIDResponse(String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations").
                queryParam("appid", apiKey).
                contentType("application/json").
                body(registerStBlankExternalIDPayload(Name, roundedLatitude, roundedLongitude, altitude100s)).
                log().all().
                post().
                then().
                log().all().
                extract().response();
    }
    public static Response registerStBlankNameResponse(String externalID, double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations").
                queryParam("appid", apiKey).
                contentType("application/json").
                body(registerStBlankNamePayload(externalID, roundedLatitude, roundedLongitude, altitude100s)).
                log().all().
                post().
                then().
                log().all().
                extract().response();
    }
    public static Response registerStBlankExternalIDAndNameResponse( double roundedLatitude, double roundedLongitude, int altitude100s) {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations").
                queryParam("appid", apiKey).
                contentType("application/json").
                body(registerStBlankExternalIDAndNamePayload( roundedLatitude, roundedLongitude, altitude100s)).
                log().all().
                post().
                then().
                log().all().
                extract().response();
    }
    public static Response registerStationWithoutLatitudeResponse(String externalID, String Name, double roundedLongitude, int altitude100s) {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations").
                queryParam("appid", apiKey).
                contentType("application/json").
                body(registerStationWithoutLatitudePayload(externalID, Name, roundedLongitude, altitude100s)).
                log().all().
                post().
                then().
                log().all().
                extract().response();
    }

    //Register API Request
    public static Response registerStationResponse(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        Response response = given().
                baseUri(WeatherBaseUrl).
                basePath("/stations").
                queryParam("appid", apiKey).
                contentType("application/json").
                body(registerStationPayload(externalID, Name, roundedLatitude, roundedLongitude, altitude100s)).
                log().all().
                post().
                then().
                log().all().
                extract().response();
        stationId = response.jsonPath().getString("ID");

        return response;
    }

    public static Response getRegisteredStationsResponse() {
        return given()
                .baseUri(WeatherBaseUrl)
                .basePath("/stations")
                .queryParam("appid", apiKey)
                .header("Accept", "application/json")
                .when()
                .get()
                .then()
                .log().all()  // uncomment to print full response in console
                .extract()
                .response();

        //return response;
    }

    public static Response updateStationResponse(String Name, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations/" + stationId).
                queryParam("appid", apiKey).
                contentType("application/json").
                body(updateStationPayload(Name, roundedLatitude, roundedLongitude, altitude100s, externalID)).
                log().all().
                put().
                then().
                log().all().
                extract().response();
    }
    public static Response updateNonExistingStationResponse(String Name, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        String nonExistingId = "69037511cbd4230001c";
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations/" + nonExistingId).
                queryParam("appid", apiKey).
                contentType("application/json").
                body(updateStationPayload(Name, roundedLatitude, roundedLongitude, altitude100s, externalID)).
                log().all().
                put().
                then().
                log().all().
                extract().response();
    }

    public static Response deleteStationResponse() {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations/" + stationId).
                queryParam("appid", apiKey).
                header("Accept", "application/json").
                //body(deleteStationPayload()).
                log().all().
                delete().
                then().
                log().all().
                extract().response();
    }

    public static Response confirmDeletionResponse() {
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations").
                queryParam("appid", apiKey).
                header("Accept", "application/json").
                //contentType("text/html").
                log().all().
                get().
                then().
                log().all().
                extract().response();
    }
    public static Response deleteNonExistingStationResponse() {
        String nonExistingId = "69037511cbd4230001c";
        return given().
                baseUri(WeatherBaseUrl).
                basePath("/stations/" + nonExistingId).
                queryParam("appid", apiKey).
                header("Accept", "application/json").
                log().all().
                delete().
                then().
                log().all().
                extract().response();
    }


}
