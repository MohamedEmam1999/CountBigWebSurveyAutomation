package Pages;

import Actions.ActionsBot;
import com.google.j2objc.annotations.Weak;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class J_AnswerDynamicTable {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By outsideClickArea = By.tagName("body");
    private final By addRowButtonInDynamicTable = By.className("web-add-2");
    private final By numberCellInDynamicTable = By.xpath("(//td//input[@step='any'])[last()]");
    public J_AnswerDynamicTable(WebDriver driver){
        this.driver=driver;
        this.bot=new ActionsBot(driver);
    }

    public void answerExistingRowInDynamicTable(){
        bot.writeNumber(numberCellInDynamicTable, 10);
    }

    public void clickOutside() {
        bot.clickOutside(outsideClickArea);
    }

    public void answerNewRowInDynamicTable(){
        bot.click(addRowButtonInDynamicTable);
        answerExistingRowInDynamicTable();
    }
}
