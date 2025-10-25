package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.Assert;

import java.time.Duration;
import java.util.logging.Level;
import java.util.List;
import java.util.ArrayList;


import demo.utils.ExcelDataProvider;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ // Lets us read the data
        ChromeDriver driver;

        SoftAssert softAssert = new SoftAssert();

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */
        @Test
        public void testCase01() throws InterruptedException {

                System.out.println("Start testcase01");
                driver.get("https://www.youtube.com/");

                String currentUrl = driver.getCurrentUrl();

                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(currentUrl.contains("youtube.com"), "Fail: You are not on the correct URL! ");
                System.out.println("Assertion passed: You are on the youtube home page");
               
                Wrappers.click(driver, By.linkText("About"));

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@class='ytabout__content']")));
                WebElement aboutText =  driver.findElement(By.xpath("//section[@class='ytabout__content']"));
                String aboutPageMessage = aboutText.getText();
                System.out.println(aboutPageMessage);

                System.out.println("End testcase01");
                
        }

        @Test
        public void testCase02() throws InterruptedException{
                System.out.println("start testCase02");
                driver.get("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@id='endpoint' and @title='Movies']")));
                Wrappers.click(driver, By.xpath("//a[@id='endpoint' and @title='Movies']"));
                Thread.sleep(4000);
                WebElement rightArrow = driver.findElement(By.xpath("//div[@id='dismissible'][.//span[text()='Top selling']]//div[@id='right-arrow']//button"));

                while (true) {

                        if (rightArrow.isDisplayed() && rightArrow.isEnabled()) {
                                rightArrow.click();
                                Thread.sleep(2000);
                        } else {
                                break;
                        }
                }

                WebElement mature = driver.findElement(By.xpath("//a[contains(@class, 'yt-simple-endpoint')][.//span[@title='Special 26']]/following-sibling::ytd-badge-supported-renderer//div//p[text()='U/A']"));
                String matureText = mature.getText();
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(matureText.contains("A"), "movie is not for mature");

                WebElement category = driver.findElement(By.xpath("//a[contains(@class, 'yt-simple-endpoint')][.//span[@title='Special 26']]/h3/following-sibling::span"));
                String categoryName = category.getText();
                boolean status = false;
                if(categoryName.equalsIgnoreCase("drama") || categoryName.equalsIgnoreCase("comedy") || categoryName.equalsIgnoreCase("animation")){
                        status=true;
                }
                
                softAssert.assertTrue(status, "movie category is not in Drama or Comedy or Animation");
                System.out.println("Movie's mature is " + matureText + " and Maovie Category is " + categoryName);
                System.out.println("End testCase02");
        }


        @Test
        public void testCase03() throws InterruptedException{
                System.out.println("start testCase03");
                driver.get("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@id='endpoint' and @title='Music']")));
                
                //Click Music
                Wrappers.click(driver, By.xpath("//a[@id='endpoint' and @title='Music']"));

                Thread.sleep(4000);

                //get all the music tiles details
                List<WebElement> allMusicTiles = driver.findElements(By.xpath("//div[@id='dismissible'][.//span[text()=\"India's Biggest Hits\"]]//div[@id='contents']/ytd-rich-item-renderer//a/span"));
                
                //store only the displayed tiles
                List<WebElement> displayedMusicTiles = new ArrayList<>();

                for (WebElement tile : allMusicTiles) {
                        if(tile.isDisplayed()){
                                displayedMusicTiles.add(tile);
                        }
                }

                //get only the rightmost tile
                WebElement rightMostTile = displayedMusicTiles.get(displayedMusicTiles.size()-1);
                String musicTileName = rightMostTile.getText();
                System.out.println("rightmost music tile name is " + musicTileName);

                //
                WebElement totalNumberOfSongsListed = rightMostTile.findElement(By.xpath(".//ancestor::yt-lockup-metadata-view-model/parent::div/preceding-sibling::a//div[text()='50 songs']"));
                String songsNumberText = totalNumberOfSongsListed.getText();
                int songsNumber = Integer.parseInt(songsNumberText.replaceAll("[^0-9]", ""));
                System.out.println("number of tracks listed "+songsNumberText);
                
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertTrue(songsNumber<=50, "number of songs are more than 50");
                softAssert.assertAll();

                System.out.println("End testCase03");

        }

        @Test
        public void testCase04() throws InterruptedException{
                System.out.println("start testCase04");
                driver.get("https://www.youtube.com/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@id='endpoint' and @title='News']")));
                
                //Click Music
                Wrappers.click(driver, By.xpath("//a[@id='endpoint' and @title='News']"));

                Thread.sleep(4000);

                //get all the latest news titles
                List<WebElement> titles = driver.findElements((By.xpath("//div[@id='dismissible'][.//span[text()='Latest news posts']]//div[@id='contents']/ytd-rich-item-renderer//div[@id='author']/a/span")));

                String Title1=null;
                String Title2=null;
                String Title3=null;

                ////get the title of top 3 news
                for (int i = 0; i < Math.min(3, titles.size()); i++) {
                        if(i==0){
                                Title1=titles.get(i).getText();
                        }else if(i==1){
                                Title2=titles.get(i).getText();
                        }else if(i==2){
                                Title3=titles.get(i).getText();
                        }
                }

                List<WebElement> bodyTexts = driver.findElements((By.xpath("//div[@id='dismissible'][.//span[text()='Latest news posts']]//div[@id='contents']/ytd-rich-item-renderer//div[@id='body']//yt-formatted-string[@id='home-content-text']")));

                String Body1=null; String Body2=null; String Body3=null;

                //get the body of top 3 news
                for (int i = 0; i < Math.min(3, titles.size()); i++) {
                        if(i==0){
                                Body1=bodyTexts.get(i).getText();
                        }else if(i==1){
                                Body2=bodyTexts.get(i).getText();
                        }else if(i==2){
                                Body3=bodyTexts.get(i).getText();
                        }
                }


                System.out.println("Title: "+Title1 +"\nBody: "+Body1);
                System.out.println("Title: "+Title2 +"\nBody: "+Body2);
                System.out.println("Title: "+Title3 +"\nBody: "+Body3);

                List<WebElement> likes = driver.findElements(By.xpath("//div[@id='dismissible'][.//span[text()='Latest news posts']]//div[@id='contents']/ytd-rich-item-renderer//div[@id='toolbar']//span[@id='vote-count-middle']"));

                int totalLikes=0;

                for (int i = 0; i < Math.min(3, titles.size()); i++) {
                        totalLikes = totalLikes+Integer.parseInt(likes.get(i).getText());
                }

                System.out.println("total likes of top 3 news: "+totalLikes);
                System.out.println("end testCase04");
        }


        @Test(dataProvider = "excelData", dataProviderClass = ExcelDataProvider.class)
        public void testCase05(String to_be_searched) throws InterruptedException{
                System.out.println("start testCase04");
                driver.get("https://www.youtube.com/");


                Wrappers.sendKeys(driver, By.xpath("//input[contains(@class, 'yt-searchbox-input')]"), to_be_searched);


                List<WebElement> views = driver.findElements(By.xpath("//ytd-video-renderer//div[@id='metadata-line']//span[contains(text(), 'views')]"));
                Thread.sleep(8000);
                
                double totalViews = 0;

                for (WebElement webElement : views) {
                        String text = webElement.getText().trim();
                        double value = 0;

                        if (text.toUpperCase().contains("M")) {
                                value = Double.parseDouble(text.replace("M", "")) * 1000000;
                                totalViews += value;
                        } else if (text.toUpperCase().contains("K")) {
                                value = Double.parseDouble(text.replace("K", "")) * 1000;
                                totalViews += value;
                        } else {
                                value = Double.parseDouble(text);
                        }
                        if (totalViews > 100000000) {
                                break;
                        }

                        totalViews += value;
                }

                System.out.println("total views reached 10crore: "+totalViews);
        }
        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest(){
                driver.close();
                driver.quit();

        }  
             
}