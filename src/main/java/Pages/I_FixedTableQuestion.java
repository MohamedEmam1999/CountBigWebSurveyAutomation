package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class I_FixedTableQuestion {
    private final WebDriver driver;
    private final ActionsBot bot;

    //Table Number locators
    private final By firstNumberCellInTable = By.xpath("(//td//input[@step='any'])[1]");
    private final By secondNumberCellInTable = By.xpath("(//td//input[@step='any'])[2]");
    private final By thirdNumberCellInTable = By.xpath("(//td//input[@step='any'])[3]");
    private final By[] numberCells = {                  //Array of number cell locators
            firstNumberCellInTable,
            secondNumberCellInTable,
            thirdNumberCellInTable
    };
    private final int[] numberAnswers = {10, 20, 30};    //Values to input in number cells

    //Table Text locators
    private final By firstTextCellInTable = By.xpath("(//td//input[@type='text' and @maxlength='1000'])[1]");
    private final By secondTextCellInTable = By.xpath("(//td//input[@type='text' and @maxlength='1000'])[2]");
    private final By thirdTextCellInTable = By.xpath("(//td//input[@type='text' and @maxlength='1000'])[3]");
    private final By[] textCells = {                    //Array of text cell locators
            firstTextCellInTable,
            secondTextCellInTable,
            thirdTextCellInTable
    };
    private final String[] textAnswers = {          //Values to input in text cells
            "Madrid",
            "Cairo",
            "Paris"
    };

    private final By overlayDDLInTable = By.xpath("//div[contains(@class,'p-overlaypanel')]");

    //Table DDL locators
    private final By firstCellForDDLInTable = By.xpath("(//input[@id ='[object Object]'])[1]");
    private final By secondCellForDDLInTable = By.xpath("(//input[@id ='[object Object]'])[2]");
    private final By thirdCellForDDLInTable = By.xpath("(//input[@id ='[object Object]'])[3]");
    private final String[] dropddownValues = {"ممتازة", "جيدة", "سيئة"};

    //Table Manual locators
    private final By firstCellForManualDDLInTable = By.xpath("(//td//div[contains(@class,'manual-question')])[1]");
    private final By secondCellForManualDDLInTable = By.xpath("(//td//div[contains(@class,'manual-question')])[2]");
    private final By thirdCellForManualDDLInTable = By.xpath("(//td//div[contains(@class,'manual-question')])[3]");
    private final By firstLevelInManualInTable = By.xpath("(//li//button[contains(@class,'p-ripple')])[1]");
    private final By lastLevelInManualInTable = By.xpath("(//li//div[contains(@class,'p-treenode-content')])[last()]");

    private final By outsideTableArea = By.className("forms-actions");


    public I_FixedTableQuestion(WebDriver driver) {
        this.bot = new ActionsBot(driver);
        this.driver = driver;
    }

    public void answerNumberColumn() {
        bot.answerNumberColumn(numberAnswers, numberCells);
    }

    public void answerTextColumn() {
        bot.answerTextColumn(textAnswers, textCells);
    }

    public void answerDropdownCell1() {
        bot.answerDDLTableCell(firstCellForDDLInTable, overlayDDLInTable, dropddownValues);
    }

    public void answerDropdownCell2() {
        bot.answerDDLTableCell(secondCellForDDLInTable, overlayDDLInTable, dropddownValues);
    }

    public void answerDropdownCell3() {
        bot.answerDDLTableCell(thirdCellForDDLInTable, overlayDDLInTable, dropddownValues);
    }

    public void answerManualCell1() {
        bot.answerManualInTable(firstCellForManualDDLInTable, firstLevelInManualInTable, lastLevelInManualInTable);
    }

    public void answerManualCell2() {
        bot.answerManualInTable(secondCellForManualDDLInTable, firstLevelInManualInTable, lastLevelInManualInTable);
    }

    public void answerManualCell3() {
        bot.answerManualInTable(thirdCellForManualDDLInTable, firstLevelInManualInTable, lastLevelInManualInTable);
    }

    public void clickOutsideTableArea() {
        bot.click(outsideTableArea);
    }

}
