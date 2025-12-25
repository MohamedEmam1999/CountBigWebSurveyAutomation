package Tests;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class a_BaseTests {
   protected WebDriver driver;
   protected A_WelcomePage welcomePage;
   protected B_QuestionsPage questionsPage;
   protected C_NumberQuestion numberQuestion;
   protected D_TextQuestion textQuestion;
   protected E_SingleLineTextQuestion singleLineTextQuestion;
   protected F_DDLQuestion ddlQuestion;
   protected G_ManualQuestion manualQuestion;
   protected H_AttachmentQuestion attachmentQuestion;
   protected I_FixedTableQuestion fixedTableQuestion;
   protected J_AnswerDynamicTable dynamicTableQuestion;
   protected M_ThankYouPage thankYouPage;

   @BeforeMethod
    public void setUp(){
       driver= new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://countbig-product-WS-qc.azurewebsites.net/f7771cbe-7649-495b-8a68-8db9f5b90a25/0?skipId=25369603-179c-4362-9792-d4bbdd75a59e&workingAreaId=c2667f60-1555-4332-bae3-924337363455");
        welcomePage= new A_WelcomePage(driver);
        numberQuestion = new C_NumberQuestion(driver);
        textQuestion = new D_TextQuestion(driver);
        singleLineTextQuestion = new E_SingleLineTextQuestion(driver);
        ddlQuestion = new F_DDLQuestion(driver);
        manualQuestion = new G_ManualQuestion(driver);
        attachmentQuestion = new H_AttachmentQuestion(driver);
        fixedTableQuestion = new I_FixedTableQuestion(driver);
        dynamicTableQuestion = new J_AnswerDynamicTable(driver);
        thankYouPage = new M_ThankYouPage(driver);


    }

    @AfterMethod
    public void tearDown(){
        driver.quit();

    }

//    @BeforeMethod
//    public void reset(){
//        driver= new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.get("https://countbig-product-WS-qc.azurewebsites.net/f7771cbe-7649-495b-8a68-8db9f5b90a25/0?skipId=25369603-179c-4362-9792-d4bbdd75a59e&workingAreaId=c2667f60-1555-4332-bae3-924337363455");
//        welcomePage= new A_WelcomePage(driver);
//        numberQuestion = new C_NumberQuestion(driver);
    //   }

}
