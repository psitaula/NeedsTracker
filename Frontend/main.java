

import GITHUB.Frontend.SurveyGUI;
import GITHUB.communityResources;

import javax.swing.*;

public class main {

    public static void main(String[] args) {

        communityResources resources = new communityResources();

        resources.addResource("32789", "Food Bank");
        resources.addResource("32789", "Housing Assistance");
        resources.addResource("32802", "Electricity Assistance");

        SwingUtilities.invokeLater(() -> {
            new SurveyGUI(resources);
        });

    }
}




