package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class K_TreePage {

    private final WebDriver driver;
    private final ActionsBot bot;
    private final By recordName = By.cssSelector("a.tree-details h2.tree-title");
    private final By addButton = By.id("button-animated");
    private final By addChild = By.linkText("Child");

    public K_TreePage(WebDriver driver){
        this.bot = new ActionsBot(driver);
        this.driver = driver;
    }

    public String getRecordName(){

        return bot.getText(recordName);
    }

    public void clickAddButton(){
        bot.click(addButton);
    }

    public L_ChildPage clickAddChild(){
        bot.click(addChild);
        return new L_ChildPage(driver);
    }
}
