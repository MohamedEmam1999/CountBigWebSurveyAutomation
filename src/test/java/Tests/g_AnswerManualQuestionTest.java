package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class g_AnswerManualQuestionTest extends a_BaseTests{

    //this test case to answer manual question
    @Test
    public void answerManualQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        manualQuestion.scrollToFifthManualQuestion();
        manualQuestion.answerFifthManualQuestion();
    }
}
