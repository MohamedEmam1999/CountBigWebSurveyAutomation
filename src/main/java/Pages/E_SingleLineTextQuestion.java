package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class E_SingleLineTextQuestion {

    private final WebDriver driver;
    private final ActionsBot bot;
    private final By thirdSingleLineTextQuestion = By.xpath("//input[@type='text' and @maxlength='1000']");
    private final By outsideClickArea = By.tagName("body");

    public E_SingleLineTextQuestion(WebDriver driver){
        this.driver = driver;
        this.bot = new ActionsBot(driver);
    }

    public void scrollToThirdSingleLineTextQuestion(){
        bot.scrollToElement(thirdSingleLineTextQuestion);
    }

    public void answerThirdSingleLineTextQuestion(String answer){
        bot.click(thirdSingleLineTextQuestion);
        bot.writeText(thirdSingleLineTextQuestion, answer);
    }

    public void clickOutside(){
        bot.clickOutside(outsideClickArea);
    }

    public String getInputText(){
        return bot.getText(thirdSingleLineTextQuestion);
    }

}
