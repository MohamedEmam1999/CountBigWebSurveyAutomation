package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import Actions.ActionsBot;
import org.openqa.selenium.interactions.Actions;

public class G_ManualQuestion {

    private final WebDriver driver;
    private final ActionsBot bot;
    private final By outsideClickArea = By.tagName("body");
    private final By fifthManualQuestion = By.className("manual-question");
    private final By firstLevelInManual = By.xpath("(//button[contains(@class,'p-ripple')])[1]");
    private final By secondLevelInManual = By.xpath("(//button[contains(@class,'p-ripple')])[2]");
    private final By thirdLevelInManual = By.xpath("(//button[contains(@class,'p-ripple')])[3]");
    private final By lastLevelInManual = By.xpath("(//div[contains(@class,'p-treenode-content')])[last()]");
    private final By locatorUsedInScroll = By.xpath("(//td//input[@step='any'])[1]");


    public G_ManualQuestion(WebDriver driver){
        this.bot = new ActionsBot(driver);
        this.driver = driver;
    }
    public void scrollToFifthManualQuestion(){
        bot.scrollToElement(locatorUsedInScroll);
    }

    public void answerFifthManualQuestion(){
        bot.click(fifthManualQuestion);
        bot.setWaitUntilVisible(firstLevelInManual);
        bot.click(firstLevelInManual);
        bot.click(secondLevelInManual);
        bot.click(thirdLevelInManual);
        bot.click(lastLevelInManual);
    }


    public void clickOutside() {
        bot.clickOutside(outsideClickArea);
    }
}
