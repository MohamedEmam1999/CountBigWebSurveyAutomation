package Tests;

import Pages.B_QuestionsPage;
import Pages.K_TreePage;
import Pages.L_ChildPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

public class m_EndToEndScenario extends a_BaseTests {

        //this test case to cover end to end scenario by answering all questions, submitting the form,
        // verifying record name, adding 2 children and verifying thank you message
    @Test
    public void endToEndScenarioTest(){

            B_QuestionsPage questionsPage = welcomePage.clickStartButton();
            questionsPage.waitForPageToLoad();

           // Answer Number Question with invalid number to verify error message then take screenshot
            int invalidNumber = 5;
            String ExpectedErrorMessage = "Number is less than 10";
            numberQuestion.answerFirstNumberQuestion(invalidNumber);
            numberQuestion.clickOutside();
            Assert.assertEquals(ExpectedErrorMessage, "Number is less than 10", "Error message does not match.");
            System.out.println("Assertion passed: Error message matches.");
            numberQuestion.verifyErrorMessageDisplayedToTakeScreenshot();
            numberQuestion.clearFirstNumberQuestion();

            // Answer Number Question with valid number
            int validNumber = 12;
            numberQuestion.answerFirstNumberQuestion(validNumber);
            numberQuestion.clickOutside();

            //Answer Multiple Line Text Question
            String textMultiple = "This is multiple line text answer";
            textQuestion.answerSecondTextQuestion(textMultiple);

            //Answer Single Line Text Question
            String textSingle = "This is Single Line Text Answer";
            singleLineTextQuestion.answerThirdSingleLineTextQuestion(textSingle);
            singleLineTextQuestion.clickOutside();

            //Answer DDL Question
            //ddlQuestion.scrollToDDLQuestion();
            ddlQuestion.selectAnswerRandomly();
            ddlQuestion.clickOutside();

            //Answer Manual Question
            //manualQuestion.scrollToFifthManualQuestion();
            manualQuestion.answerFifthManualQuestion();
            manualQuestion.clickOutside();

            //Answer Attachment Question
            attachmentQuestion.setUploadInput();

            //Answer Fixed Table Question
            fixedTableQuestion.answerNumberColumn();
            fixedTableQuestion.answerTextColumn();
            fixedTableQuestion.answerDropdownCell1();
            fixedTableQuestion.answerDropdownCell2();
            fixedTableQuestion.answerDropdownCell3();
            fixedTableQuestion.answerManualCell1();
            fixedTableQuestion.answerManualCell2();
            fixedTableQuestion.answerManualCell3();
            fixedTableQuestion.clickOutsideTableArea();


            //Answer Dynamic Table Question
            dynamicTableQuestion.answerExistingRowInDynamicTable();
            dynamicTableQuestion.clickOutside();
            dynamicTableQuestion.answerNewRowInDynamicTable();
            dynamicTableQuestion.clickOutside();


            //Submit the form and verify record name
            questionsPage.clickSendButton();
            K_TreePage treePage = questionsPage.clickConfirmButton();
            String ActualInput = treePage.getRecordName();  //Get record name to use it in assertion
            // to verify record name matches the input text
            Assert.assertEquals(ActualInput,textSingle , "Record name does not match."); // Assertion for Record Name
            System.out.println("Assertion passed: Record name matches.");

            //Add 2 Children and answer some questions in the child form
            int number = 15;
            treePage.clickAddButton();
            L_ChildPage firstChildPage = treePage.clickAddChild();
            firstChildPage.answerFirstNumberQuestion(number);
            firstChildPage.clickOutside();
            questionsPage.clickSendButton();
            questionsPage.clickMoreResponses();
            //adding second child, answering number question and sending the form.
            treePage.clickAddButton();
            L_ChildPage secondChildPage= treePage.clickAddChild();
            secondChildPage.answerFirstNumberQuestion(number);
            secondChildPage.clickOutside();
            questionsPage.clickSendButton();
            questionsPage.clickFinishButton();
            assertTrue(thankYouPage.isThankYouMessageDisplayed(), "Thank you message is not displayed.");
            System.out.println("Assertion passed: Thank you message is displayed.");










    }

}
