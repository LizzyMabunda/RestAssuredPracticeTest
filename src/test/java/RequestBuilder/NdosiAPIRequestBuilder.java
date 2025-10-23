package RequestBuilder;

import io.restassured.response.Response;

import static Common.BasePaths.NdosiBaseUrl;
import static PayloadBuilder.NdosiAPIPayloadBuilder.loginPayload;
import static io.restassured.RestAssured.given;

public class NdosiAPIRequestBuilder {

    public static Response loginResponse(String email,String password) {
        return given().
                baseUri(NdosiBaseUrl).
                basePath("/login").
                contentType("application/json").
                body(loginPayload(email,password)).
                log().all().
                post().
                then().
                log().all().
                extract().response();
    }
}
