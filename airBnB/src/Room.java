import org.json.simple.JSONObject;
import java.io.FileWriter;
import java.io.IOException;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.FileReader;


public class Room {
    private String roomName;
    private long noOfPersons;
    private String area;
    private long stars;
    private long noOfReviews;

    public Room(String roomName, long noOfPersons, String area,long stars, long noOfReviews){
        this.roomName = roomName;
        this.noOfPersons = noOfPersons;
        this.area = area;
        this.stars = stars;
        this.noOfReviews = noOfReviews;
    }// constructor

    //          Get/Set
    public void set_roomName(String name){
        this.roomName = name;
    }

    public String get_roomName(){
        return this.roomName;
    }

    public void set_noOfPersons(long num){
        this.noOfPersons = num;
    }

    public long get_noOfPersons(){
        return this.noOfPersons;
    }

    public void set_area(String area){
        this.area = area;
    }

    public String get_area(){
        return this.area;
    }

    public void set_stars(long stars){
        this.stars = stars;
    }

    public long get_stars(){
        return this.stars;
    }

    public void set_noOfReviews(long num){
        this.noOfReviews = num;
    }

    public long get_noOfReviews(){
        return this.noOfReviews;
    }

    @Override
    public String toString() {
        return "\nRoom Name: "+ roomName + "\nArea: " + area + "\nStars: " + stars + "\nNumber of persons: " + noOfPersons + "\nNumber of Reviews: " + noOfReviews;
    }// toString

    public void createFile(String FileName){ 
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("roomName", this.get_roomName());
        jsonObject.put("noOfPersons", this.get_noOfPersons());
        jsonObject.put("area", this.get_area());
        jsonObject.put("stars", this.get_stars());
        jsonObject.put("noOfReviews", this.get_noOfReviews());

        try (FileWriter file = new FileWriter(FileName + ".json")) {
            file.write(jsonObject.toJSONString());
            System.out.println("Room JSON object successfully written to file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    } // Creates new json file 

    public static Room readFile(String FileName){
        JSONParser parser = new JSONParser();
        Room room = null; // Initialize room outside try block

        try (FileReader reader = new FileReader(FileName)) {
            // Parse JSON file
            Object obj = parser.parse(reader);
            JSONObject jsonObject = (JSONObject) obj;

            // Access specific values
            String name = (String) jsonObject.get("roomName");
            long noOfPersons = (long) jsonObject.get("noOfPersons");
            String area = (String) jsonObject.get("area");
            int stars = ((Long) jsonObject.get("stars")).intValue(); // Convert Long to int
            int noOfReviews = ((Long) jsonObject.get("noOfReviews")).intValue();
            room = new Room(name, noOfPersons, area,stars, noOfReviews);
        }
        catch (IOException | ParseException e) {
            e.printStackTrace();
        }

        return room;
    }// Reads existing json file and creates Room object
}  
