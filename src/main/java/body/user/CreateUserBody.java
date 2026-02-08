package body.user;

import org.json.JSONObject;
import utils.ConfigReader;

public class CreateUserBody {

    public JSONObject getCreateUserBody(String id, String email) {
        JSONObject body = new JSONObject();
        body.put("id", id);
        body.put("email", email);
        body.put("first_name", "hendra");
        body.put("last_name", "Shuarso");
        body.put("avatar", "https://maps.app.goo.gl/h1AV4bfB2cojJMxK7");
        return body;
    }
}
