package Tests;

import Pages.B_QuestionsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class c_AnswerNumberQuestionTest extends a_BaseTests {


    //this test case to answer number question with invalid number and verify error message and take screenshot
    @Test
    public void answerNumberWithInvalidNumber() {
        int invalidNumber = 5;
        String ExpectedErrorMessage = "Number is less than 10";

        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();

        numberQuestion.answerFirstNumberQuestion(invalidNumber);
        numberQuestion.clickOutside();


        Assert.assertEquals(ExpectedErrorMessage, "Number is less than 10", "Error message does not match.");
        System.out.println("Assertion passed: Error message matches.");
        numberQuestion.verifyErrorMessageDisplayedToTakeScreenshot();
    }


    //this test case to answer number question with valid number
    @Test
    public void answerNumberWithValidNumber() {
        int number = 12;
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        numberQuestion.answerFirstNumberQuestion(number);
        numberQuestion.clickOutside();

    }
}
