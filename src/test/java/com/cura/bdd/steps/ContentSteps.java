package com.cura.bdd.steps;

import com.cura.bdd.context.ScenarioContext;
import com.cura.pages.AppointmentPage;
import com.cura.pages.ConfirmationPage;
import com.cura.pages.Footer;
import com.cura.pages.HomePage;
import com.cura.pages.LoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/** Static page content (hero, footer, demo account) and form behaviour around the visit date. */
public class ContentSteps {

    private final ScenarioContext ctx;

    public ContentSteps(ScenarioContext ctx) {
        this.ctx = ctx;
    }

    @When("I focus the visit date field")
    public void iFocusTheVisitDateField() {
        ctx.appointment().openDatePicker();
    }

    @Then("the page title is {string}")
    public void thePageTitleIs(String title) {
        assertEquals(ctx.home().pageTitle(), title, "Page title");
    }

    @Then("the hero shows the heading {string} and the tagline {string}")
    public void theHeroShowsTheHeadingAndTheTagline(String heading, String tagline) {
        HomePage home = ctx.home();
        assertEquals(home.heroHeading(), heading, "Hero heading");
        assertEquals(home.heroTagline(), tagline, "Hero tagline");
    }

    /** Keys: name, address, phone, email. */
    @Then("the footer shows:")
    public void theFooterShows(Map<String, String> expected) {
        Footer footer = new Footer(ctx.driver());
        expected.forEach((key, value) -> {
            String actual = switch (key) {
                case "name" -> footer.name();
                case "address" -> footer.address();
                case "phone" -> footer.phone();
                case "email" -> footer.email();
                default -> throw new IllegalArgumentException("Unknown footer field: " + key);
            };
            assertEquals(actual, value, "Footer " + key);
        });
    }

    @Then("the footer email links to {string}")
    public void theFooterEmailLinksTo(String href) {
        assertEquals(new Footer(ctx.driver()).emailLink(), href, "Footer e-mail link");
    }

    @Then("the demo account shown is {string} with password {string}")
    public void theDemoAccountShownIsWithPassword(String username, String password) {
        LoginPage login = ctx.login();
        assertEquals(login.demoUsername(), username, "Demo username");
        assertEquals(login.demoPassword(), password, "Demo password");
    }

    @Then("the demo account fields are read-only")
    public void theDemoAccountFieldsAreReadOnly() {
        assertTrue(ctx.login().areDemoFieldsReadOnly(), "Demo account fields read-only");
    }

    /** Same keys as the defaults table: facility, readmission, program, comment. */
    @Then("the appointment form still shows:")
    public void theAppointmentFormStillShows(Map<String, String> expected) {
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

    @Then("a date picker is shown")
    public void aDatePickerIsShown() {
        assertTrue(ctx.appointment().isDatePickerShown(), "Date picker is shown");
    }

    @Then("the confirmation notice is {string}")
    public void theConfirmationNoticeIs(String notice) {
        assertEquals(new ConfirmationPage(ctx.driver()).notice(), notice, "Confirmation notice");
    }
}
