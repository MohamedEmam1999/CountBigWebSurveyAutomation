package Tests;

import Pages.B_QuestionsPage;
import Pages.K_TreePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class k_TreePageTest extends a_BaseTests {

    //this test case to verify that record name matches the input text from single line text question
    @Test
    public void verifyRecordName(){
        String text = "This is Single Line Text Answer";

        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        singleLineTextQuestion.answerThirdSingleLineTextQuestion(text);
        singleLineTextQuestion.clickOutside();
        questionsPage.clickSendButton();
        K_TreePage treePage = questionsPage.clickConfirmButton();
        String ActualInput = treePage.getRecordName();  //Get record name to use it in assertion

// to verify record name matches the input text
        Assert.assertEquals(ActualInput, text, "Record name does not match."); // Assertion for Record Name
        System.out.println("Assertion passed: Record name matches.");

    }
}
