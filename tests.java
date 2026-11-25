
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class tests {




        //all setters work the same so i only need one
        @Test
        void testHousingSetter() {
            services community = new services(true, true, true);

            community.setHousing(false);

            assertFalse(community.getHousing());
        }

        @Test
        void testHousingGap() {


            services community = new services(true, true, true);
            gapIdentifier gap = new gapIdentifier(community);


            gap.check("I need housing");


            assertFalse(community.getHousing());
            assertTrue(community.getFood());
            assertTrue(community.getElectric());
        }


        @Test
        void testListenerNotification() {


            services community = new services(true, true, true);
            surveyInput survey = new surveyInput();
            gapIdentifier gap = new gapIdentifier(community);


            survey.addListener(gap);

            survey.addResponse("I need food");

            assertFalse(community.getFood());
            assertTrue(community.getHousing());
        }


        @Test
        void testNoMatchingKeyword() {
            services community = new services(true, true, true);
            gapIdentifier gap = new gapIdentifier(community);

            gap.check("I enjoy living here");

            assertTrue(community.getHousing());
            assertTrue(community.getFood());
            assertTrue(community.getElectric());
        }

        @Test
        void testEmptySurvey() {
            surveyInput survey = new surveyInput();

            assertEquals(0, survey.getResponse().size());
        }


        @Test
        void testFoodGap() {
            services community = new services(true, true, true);
            gapIdentifier gap = new gapIdentifier(community);

            gap.check("I need food");

            assertFalse(community.getFood());
            assertTrue(community.getHousing());
            assertTrue(community.getElectric());

        }

        @Test
        void testConstructorWithFalseValues() {
            services community = new services(false, false, false);

            assertFalse(community.getHousing());
            assertFalse(community.getFood());
            assertFalse(community.getElectric());
        }
        //havent reallly used this yet added for code coverage
        @Test
        void testResourceConstructor() {

            communityResources resources = new communityResources();

            resources.addResource("32789", "Food Bank");
            resources.addResource("32789", "Housing Assistance");
            resources.addResource("32802", "Electricity Assistance");

            assertEquals(2, resources.returnResources("32789").size());

            assertTrue(resources.returnResources("32789").contains("Food Bank"));
        }



        @Test
        void testAllObserversNotified() {

            surveyInput survey = new surveyInput();

            services community1 = new services(true, true, true);
            services community2 = new services(true, true, true);

            gapIdentifier gap1 = new gapIdentifier(community1);
            gapIdentifier gap2 = new gapIdentifier(community2);

            survey.addListener(gap1);
            survey.addListener(gap2);

            survey.addResponse("I need food");

            assertFalse(community1.getFood());
            assertFalse(community2.getFood());
        }

        @Test
        void testRemovedObserverNotNotified() {

            surveyInput survey = new surveyInput();

            services community1 = new services(true, true, true);
            services community2 = new services(true, true, true);

            gapIdentifier gap1 = new gapIdentifier(community1);
            gapIdentifier gap2 = new gapIdentifier(community2);

            survey.addListener(gap1);
            survey.addListener(gap2);

            survey.removeListener(gap1);

            survey.addResponse("I need housing");

            assertTrue(community1.getHousing());
            assertFalse(community2.getHousing());
        }

        @Test
        void testZeroObservers() {

            surveyInput survey = new surveyInput();

            assertDoesNotThrow(() -> {
                survey.addResponse("I need electricity");
            });

            assertEquals(1, survey.getResponse().size());
            assertTrue(survey.getResponse().contains(
                    "I need electricity"));
        }

    @Test
    void testZipcodeWithLeadingZero() {
        surveyInput survey = new surveyInput();

        survey.setZipcode("03101");

        assertEquals("03101", survey.getZipcode());
    }

    @Test
    void testMultipleKeywords() {

        services community = new services(true, true, true);
        gapIdentifier gap = new gapIdentifier(community);


        gap.check("I need housing, food, and electric assistance");

        assertFalse(community.getHousing());
        assertFalse(community.getFood());
        assertFalse(community.getElectric());
    }

    @Test
    void testAddResponse() {
        surveyInput survey = new surveyInput();

        survey.addResponse("I need housing");

        assertEquals(1, survey.getResponse().size());
        assertEquals("I need housing", survey.getResponse().get(0));
    }

    @Test
    void testRemoveResponse() {
        surveyInput survey = new surveyInput();

        survey.addResponse("I need food");
        survey.addResponse("I need housing");

        survey.removeResponse(0);

        assertEquals(1, survey.getResponse().size());
        assertEquals("I need housing", survey.getResponse().get(0));
    }

    @Test
    void testClearResponses() {
        surveyInput survey = new surveyInput();

        survey.addResponse("I need food");
        survey.addResponse("I need housing");

        survey.clearResponses();

        assertEquals(0, survey.getResponse().size());
    }


    @Test
    void testInvalidRemove() {
        surveyInput survey = new surveyInput();

        assertThrows(IllegalArgumentException.class,
                () -> survey.removeResponse(-1));
    }

    @Test
    void testUpdateGaps() {
        services community = new services(true, true, true);
        surveyInput survey = new surveyInput();
        gapIdentifier gap = new gapIdentifier(community);

        survey.addListener(gap);

        survey.addResponse("I need housing");
        survey.addResponse("I need food");

        assertFalse(community.getHousing());
        assertFalse(community.getFood());

        survey.removeResponse(0);
        gap.updateGaps(survey);

        assertTrue(community.getHousing());
        assertFalse(community.getFood());
    }



}

