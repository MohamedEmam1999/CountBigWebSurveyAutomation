package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class f_AnswerDDLQuestionTest extends a_BaseTests{

//this test case to answer DDL question by selecting a random answer
    @Test
    public void answerDDLQuestionTest(){
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        ddlQuestion.scrollToDDLQuestion();
        ddlQuestion.selectAnswerRandomly();
    }
}
