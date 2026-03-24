package Driver;

import java.util.HashMap;
import java.util.Map;

public class SenarioContext {
    //This Clas if for you if you want to reuse step from another stepfile, put it in to the hashmap instead of a private
    //instance field
    private Map<String, Object> data = new HashMap<>();

    //Initlized the default admin account
    public SenarioContext(){
        this.set("d_user","test");
        this.set("d_pass","test");
    }

    public <T> void set(String key, T value) {
        data.put(key, value);
    }

    public <T> T get(String key) {
        return (T) data.get(key);
    }
}
