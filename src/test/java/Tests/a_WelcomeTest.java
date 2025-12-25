package Tests;

import Pages.B_QuestionsPage;
import org.openqa.selenium.By;

import org.testng.Assert;
import org.testng.annotations.Test;



public class a_WelcomeTest extends a_BaseTests {


//test to verify display of Welcome Page
    @Test
    public void verifyDisplayOfWelcomePage() {
        welcomePage.waitForPageToLoad();
        System.out.println("Welcome Page is displayed successfully.");
    }

}