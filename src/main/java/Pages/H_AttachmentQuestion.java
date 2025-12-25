package Pages;

import Actions.ActionsBot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class H_AttachmentQuestion {
    private final WebDriver driver;
    private final ActionsBot bot;
    private final By locatorUsedInScroll = By.xpath("(//td//input[@step='any'])[1]");
    private final  By uploadInput = By.xpath("//input[@type='file']");
    private final By uploadProgressBar = By.xpath("//div[@aria-valuenow='200']");
    private final String filePath = "C:\\Users\\Mohamed.emam\\Downloads\\translation.png";

    public H_AttachmentQuestion(WebDriver driver){
        this.driver=driver;
        this.bot=new ActionsBot(driver);
    }

    public void setUploadInput(){
        bot.scrollToElement(locatorUsedInScroll);
        bot.uploadFile(uploadInput, filePath);
        bot.setWaitUntilVisible(uploadProgressBar);
    }
}
