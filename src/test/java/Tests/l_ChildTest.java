package Tests;

import Pages.B_QuestionsPage;
import Pages.K_TreePage;
import Pages.L_ChildPage;
import org.testng.annotations.Test;

public class l_ChildTest extends a_BaseTests {

    //this test case to add a child and answer number question in child page
    @Test
    public void AnswerFirstChildTest() {
        String text = "This is Single Line Text Answer";
        int number = 15;

        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        singleLineTextQuestion.answerThirdSingleLineTextQuestion(text);
        singleLineTextQuestion.clickOutside();
        questionsPage.clickSendButton();
        K_TreePage treePage = questionsPage.clickConfirmButton();
        treePage.clickAddButton();
        L_ChildPage firstChildPage = treePage.clickAddChild();
        firstChildPage.answerFirstNumberQuestion(number);
        firstChildPage.clickOutside();
        questionsPage.clickSendButton();
        questionsPage.clickConfirmButton();

    }


    //this test case to add second child and answer number question in second child page
    @Test
    public void AnswerSecondChildTest() {
        String text = "This is Single Line Text Answer";
        int number = 15;

        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        singleLineTextQuestion.answerThirdSingleLineTextQuestion(text);
        singleLineTextQuestion.clickOutside();
        questionsPage.clickSendButton();
        K_TreePage treePage = questionsPage.clickConfirmButton();
        treePage.clickAddButton();
        L_ChildPage firstChildPage = treePage.clickAddChild();
        firstChildPage.answerFirstNumberQuestion(number);
        firstChildPage.clickOutside();
        questionsPage.clickSendButton();
        questionsPage.clickConfirmButton();

        //adding second child, answering number question and sending the form.
        treePage.clickAddButton();
        L_ChildPage secondChildPage= treePage.clickAddChild();
        secondChildPage.answerFirstNumberQuestion(number);
        secondChildPage.clickOutside();
        questionsPage.clickSendButton();
        questionsPage.clickConfirmButton();
    }
}
