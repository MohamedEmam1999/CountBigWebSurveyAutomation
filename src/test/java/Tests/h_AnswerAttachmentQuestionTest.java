package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class h_AnswerAttachmentQuestionTest extends a_BaseTests{

    //this test case to answer attachment question by uploading a file
   @Test
    public void answerAttachmentQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        attachmentQuestion.setUploadInput();
    }
}
