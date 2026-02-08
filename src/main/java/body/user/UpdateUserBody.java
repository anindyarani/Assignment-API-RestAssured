package body.user;

import org.json.JSONObject;
import org.json.JSONTokener;
import utils.Utils;

import java.io.FileInputStream;

public class UpdateUserBody {
    public JSONObject getBodyFromFile(String filePath) throws Exception {
        FileInputStream file = new FileInputStream(filePath);
        JSONObject body = new JSONObject(new JSONTokener(file));
        body.put("id", "2");
        body.put("first_name", "hendraa");
        body.put("first_name", "Suharso");
        body.put("avatar", "");
        file.close();
        return body;
    }
}
