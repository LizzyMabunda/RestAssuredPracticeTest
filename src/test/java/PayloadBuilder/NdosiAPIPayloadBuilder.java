package PayloadBuilder;

import org.json.simple.JSONObject;

public class NdosiAPIPayloadBuilder {

    public static JSONObject loginPayload(String email,String password) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("email", email);
        jsonObject.put("password", password);

        return jsonObject;
    }
}
