
import java.util.ArrayList;
import java.util.Scanner;

public class surveyInput {
    private ArrayList<String> responses = new ArrayList<>();
    private ArrayList<Listener> listen = new ArrayList<>();

    private String zipcode = "";

    public void setZipcode(String zipcode) {

        if (zipcode == null || !zipcode.matches("\\d{5}")) {
            throw new IllegalArgumentException("Enter a valid 5-digit ZIP code.");
        }

        this.zipcode = zipcode;
    }

    public String getZipcode() {
        return zipcode;
    }

    public void addListener(Listener listener) {
        listen.add(listener);

    }

    public void removeListener(Listener listener) {
        listen.remove(listener);
    }

    public void addResponse(String response) {
        if (response == null || response.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a response.");
        }

        responses.add(response);

        for (Listener listener : listen) {
            listener.responseAdded(response);
        }
    }

    public void zipcodeEnter() {
        System.out.println("What is your zipcode?");
        Scanner zip = new Scanner(System.in);
        String zipcode = zip.nextLine();

        setZipcode(zipcode);
    }

    public void removeResponse(int index) {
        if (index < 0 || index >= responses.size()) {
            throw new IllegalArgumentException("Select a response.");
        }

        responses.remove(index);
    }

    public void clearResponses() {
        responses.clear();
    }

    public ArrayList<String> getResponse() {
        return new ArrayList<>(responses);
    }
}
