package vr_Tiger;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJSON {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		//Step 1 : Parse json physical file into java Object using Json parse class
		JSONParser parser =  new JSONParser();
        Object obj = parser.parse(new FileReader(("C:\\Users\\Admin\\Desktop\\DATA\\appCommonData.json")));
        
        //step:2 Convert java object into json object by Downcasting
        JSONObject map = (JSONObject)obj;
		//Step:3 get the value from json file using key
        System.out.println(map.get("url"));
        System.out.println(map.get("browser"));
        System.out.println(map.get("password"));
        System.out.println(map.get("username"));
        System.out.println(map.get("url"));
        System.out.println(map.get("timeout"));

	}
 
}
 