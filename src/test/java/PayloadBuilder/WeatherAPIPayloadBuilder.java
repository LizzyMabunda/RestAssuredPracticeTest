package PayloadBuilder;

import org.json.simple.JSONObject;

public class WeatherAPIPayloadBuilder {

    public static JSONObject registerStBlankExternalIDPayload(String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", "");
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStBlankNamePayload(String externalID, double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", "");
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStBlankExternalIDAndNamePayload( double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", "");
        jsonObject.put("name", "");
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithoutLatitudePayload(String externalID, String Name, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", " ");
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithoutLongitudePayload(String externalID, String Name, double roundedLatitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", " ");
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithoutAPIPKeyPayload(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithInvalidAPIPKeyPayload(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithExistingExternalIDPayload(String externalID, String Name, double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }

    public static JSONObject registerStBlankSpaceExternalIDAndNamePayload( double roundedLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", " ");
        jsonObject.put("name", " ");
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithInvalidLatitudePayload(String externalID, String Name, double invalidLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", invalidLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithInvalidLongitudePayload(String externalID, String Name, double roundedLatitude, double invalidLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", invalidLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject registerStationWithStringLatitudePayload(String externalID, String Name, String stringLatitude, double roundedLongitude, int altitude100s) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", Name);
        jsonObject.put("latitude", stringLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }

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
    public static JSONObject updateStationPayload(String UpdatedName, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", UpdatedName);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject updateNonExistingStationPayload(String UpdatedName, double roundedLatitude, double roundedLongitude, int altitude100s, String externalID) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("external_id", externalID);
        jsonObject.put("name", UpdatedName);
        jsonObject.put("latitude", roundedLatitude);
        jsonObject.put("longitude", roundedLongitude);
        jsonObject.put("altitude", altitude100s);

        return jsonObject;
    }
    public static JSONObject deleteStationPayload(){
        JSONObject jsonObject = new JSONObject();

        return jsonObject;
    }
    public static JSONObject confirmDeletionPayload(){
        JSONObject jsonObject = new JSONObject();

        return jsonObject;
    }
    public static JSONObject deleteNonExistingStationPayload(){
        JSONObject jsonObject = new JSONObject();

        return jsonObject;
    }
}
