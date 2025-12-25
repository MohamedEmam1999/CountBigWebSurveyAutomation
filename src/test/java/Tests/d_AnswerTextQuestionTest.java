package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class d_AnswerTextQuestionTest extends a_BaseTests{

    //this test case to answer multiple line text question
    @Test
    public void answerTextQuestion(){
        String text = "This is multiple line text answer";

        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        textQuestion.answerSecondTextQuestion(text);

    }
}
