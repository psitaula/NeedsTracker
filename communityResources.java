
import java.util.HashMap;
import java.util.ArrayList;

public class communityResources {

    private HashMap<String, ArrayList<String>> resourcesByZip;

    public communityResources() {
        resourcesByZip = new HashMap<>();
    }

    // Add a resource to a ZIP code
    public void addResource(String zipcode, String resource) {

        if (!resourcesByZip.containsKey(zipcode)) {
            resourcesByZip.put(zipcode, new ArrayList<>());
        }

        resourcesByZip.get(zipcode).add(resource);
    }


    public ArrayList<String> compareZip(String zipcode) {

        if (resourcesByZip.containsKey(zipcode)) {
            return returnResources(zipcode);
        }

        return new ArrayList<>();
    }


    public ArrayList<String> returnResources(String zipcode) {
        return new ArrayList<>(
                resourcesByZip.getOrDefault(zipcode, new ArrayList<>())
        );
    }
}
