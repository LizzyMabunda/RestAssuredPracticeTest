package PayloadBuilder;

import org.json.simple.JSONObject;

public class WeatherAPIPayloadBuilder {

    public static JSONObject registerStationPayload(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject GetRegisteredStationsPayload(){
        JSONObject jsonObject = new JSONObject();

        return jsonObject;
    }
    public static JSONObject updateStationPayload(String Name, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
}
