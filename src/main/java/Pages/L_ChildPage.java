package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class L_ChildPage {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By firstNumberQuestion = By.xpath("(//input[@type='number'])[1]");
    private final By outsideClickArea = By.tagName("body");



    public L_ChildPage(WebDriver driver){
        this.driver=driver;
        this.bot=new ActionsBot(driver);
    }
    public void answerFirstNumberQuestion(int number) {
        bot.writeNumber(firstNumberQuestion, number);
    }

    public void clickOutside() {
        bot.click(outsideClickArea);
    }

}
