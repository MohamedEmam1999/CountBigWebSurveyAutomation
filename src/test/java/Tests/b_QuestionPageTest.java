package Tests;

import Pages.B_QuestionsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class b_QuestionPageTest extends a_BaseTests{
//test to verify navigation from Welcome Page to Questions Page
    @Test
    public void testNavigationToQuestionsPage() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        By QuestionPageIdentifier = questionsPage.getBackButton();
        questionsPage.waitForPageToLoad();
        Assert.assertTrue(driver.findElement(QuestionPageIdentifier).isDisplayed(), "Failed to navigate to Questions Page");
        System.out.println("Successfully navigated to Questions Page from Welcome Page");
    }
}
