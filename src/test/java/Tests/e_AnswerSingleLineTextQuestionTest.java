package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class e_AnswerSingleLineTextQuestionTest extends a_BaseTests{

    //this test case to answer single line text question
    @Test
    public void answerSingleLineTextQuestion(){
        String text = "This is Single Line Text Answer";

        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        singleLineTextQuestion.scrollToThirdSingleLineTextQuestion();
        singleLineTextQuestion.answerThirdSingleLineTextQuestion(text);
        singleLineTextQuestion.clickOutside();
    }

}
