package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class F_DDLQuestion {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By fourthDDLQuestion = By.className("p-dropdown-label");
    private final By outsideClickArea = By.tagName("body");
    private final String [] dropdownValues= {"ممتاز", "جيد", "سيئ"};

    public F_DDLQuestion(WebDriver driver){
        this.driver=driver;
        this.bot=new ActionsBot(driver);
    }

    public void scrollToDDLQuestion(){
        bot.scrollToElement(fourthDDLQuestion);
    }
    public void selectAnswerRandomly(){
        bot.selectAnswerRandomly(fourthDDLQuestion,dropdownValues);
    }

    public void clickOutside() {
        bot.clickOutside(outsideClickArea);
    }
}
