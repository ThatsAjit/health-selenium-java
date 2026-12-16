package com.cura.bdd.steps;

import com.cura.bdd.context.ScenarioContext;
import com.cura.pages.AppointmentPage;
import com.cura.pages.ProfilePage;
import com.cura.pages.SideMenu;
import io.cucumber.java.en.Then;

import java.util.List;
import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

/** Side-menu navigation, the profile page and the appointment form's default values. */
public class NavigationSteps {

    private final ScenarioContext ctx;

    public NavigationSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @Then("the menu lists exactly:")
    public void theMenuListsExactly(List<String> expected) {
        assertEquals(new SideMenu(ctx.driver()).open().menuItems(), expected, "Menu items");
    }

    @Then("the menu does not offer {string}")
    public void theMenuDoesNotOffer(String link) {
        assertFalse(new SideMenu(ctx.driver()).open().links().contains(link), "Menu offers " + link);
    }

    @Then("I am on the profile page")
    public void iAmOnTheProfilePage() {
        assertTrue(new ProfilePage(ctx.driver()).waitForLoad().isDisplayed(), "Profile heading is shown");
        assertTrue(ctx.driver().getCurrentUrl().contains("profile.php#profile"), ctx.driver().getCurrentUrl());
    }

    @Then("the profile page says {string}")
    public void theProfilePageSays(String notice) {
        assertEquals(new ProfilePage(ctx.driver()).notice(), notice, "Profile notice");
    }

    /** Logged in, the form is part of the home page itself, so only its presence is checked, not the URL. */
    @Then("the appointment form is shown")
    public void theAppointmentFormIsShown() {
        assertTrue(new AppointmentPage(ctx.driver()).waitForLoad().isDisplayed(), "Appointment form is shown");
    }

    @Then("the appointment form has the defaults:")
    public void theAppointmentFormHasTheDefaults(Map<String, String> expected) {
        AppointmentPage form = ctx.appointment();
        expected.forEach((key, value) -> {
            String actual = switch (key) {
                case "facility" -> form.selectedFacility();
                case "readmission" -> form.isReadmissionApplied() ? "Yes" : "No";
                case "program" -> form.selectedProgram();
                case "comment" -> form.comment();
                default -> throw new IllegalArgumentException("Unknown form field: " + key);
            };
            assertEquals(actual, value == null ? "" : value, key);
        });
    }
}
