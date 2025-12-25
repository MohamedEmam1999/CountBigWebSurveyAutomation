package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class j_AnswerDynamicTableQuestion extends a_BaseTests{

    //this test case to answer dynamic table question by answering existing row and adding new row
    @Test
    public void answerDynamicTableQuestionTest(){
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        dynamicTableQuestion.answerExistingRowInDynamicTable();
        dynamicTableQuestion.answerNewRowInDynamicTable();
    }
}
