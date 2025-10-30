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
    static String stationId;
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
        Response response = given()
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

        return response;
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


}
