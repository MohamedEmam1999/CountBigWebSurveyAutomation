package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class D_TextQuestion {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By secondTextQuestion = By.xpath("//textarea[@maxlength='4000']");
    private final By outsideClickArea = By.tagName("body");
    public D_TextQuestion(WebDriver driver){
        this.driver=driver;
        this.bot=new ActionsBot(driver);
    }


    public void answerSecondTextQuestion(String answer){
        bot.click(secondTextQuestion);
        bot.writeText(secondTextQuestion,answer);
        bot.clickOutside(outsideClickArea);
    }



}
