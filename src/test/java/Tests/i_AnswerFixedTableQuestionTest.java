package Tests;

import Pages.B_QuestionsPage;
import org.testng.annotations.Test;

public class i_AnswerFixedTableQuestionTest extends a_BaseTests{

    //this test case to answer all parts of fixed table question
    @Test
    public void answerFixedTableQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        fixedTableQuestion.answerNumberColumn();
        fixedTableQuestion.answerTextColumn();
        fixedTableQuestion.answerDropdownCell1();
        fixedTableQuestion.answerDropdownCell2();
        fixedTableQuestion.answerDropdownCell3();
        fixedTableQuestion.answerManualCell1();
        fixedTableQuestion.answerManualCell2();
        fixedTableQuestion.answerManualCell3();
        fixedTableQuestion.clickOutsideTableArea();
    }

    //this test case to answer number column of fixed table question
    @Test
    public void answerNumberColumnFixedTableQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        fixedTableQuestion.answerNumberColumn();
    }

    //this test case to answer text column of fixed table question
    @Test
    public void answerTextColumnFixedTableQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        fixedTableQuestion.answerTextColumn();
    }

    //this test case to answer dropdown cells of fixed table question
    @Test
    public void answerDropdownCellsFixedTableQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        fixedTableQuestion.answerDropdownCell1();
        fixedTableQuestion.answerDropdownCell2();
        fixedTableQuestion.answerDropdownCell3();
    }

    //this test case to answer manual cells of fixed table question
    @Test
    public void answerManualCellsFixedTableQuestionTest() {
        B_QuestionsPage questionsPage = welcomePage.clickStartButton();
        questionsPage.waitForPageToLoad();
        fixedTableQuestion.answerManualCell1();
        fixedTableQuestion.answerManualCell2();
        fixedTableQuestion.answerManualCell3();
    }


}
