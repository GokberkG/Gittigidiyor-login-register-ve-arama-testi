package org.test.method;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.test.driver.Driver;

import java.time.Duration;


public class Method {

    WebDriver driver;
    FluentWait<WebDriver>wait;
    JavascriptExecutor jsDriver;
    public  Method (){

        this.driver= Driver.driver;
        wait=setFluentWait(30);
        jsDriver=(JavascriptExecutor) driver;
    }



    public WebElement findElement (By by){

        return driver.findElement(by);
    }


    public FluentWait<WebDriver> setFluentWait(long timeout){
        return new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(300))
                .ignoring(NoSuchElementException.class);
    }

    public WebElement findElementWait (By by){

        return wait.until(ExpectedConditions.presenceOfElementLocated(by));
    }


    public String getText (By by){
        return findElementWait(by).getText();
    }

    public void sendKeys(By by, String text){
        findElementWait(by).sendKeys(text);
    }

    public boolean isElementVisible(By by, long timeout){
        try {
            setFluentWait(timeout).until(ExpectedConditions.visibilityOfElementLocated(by));
            return true;
        }catch (Exception e ){
            return false;
        }
    }

    public boolean isElementClickable(By by, long timeout){
        try {
            setFluentWait(timeout).until(ExpectedConditions.elementToBeClickable(by));
            return true;
        }catch (Exception e ){
            return false;
        }
    }


    public void click(By by){
        findElementWait(by).click();
    }

    public String getValue(By by){

        return jsDriver.executeScript("return arguments[0].value;",findElementWait(by)).toString();
    }


    public void hoverElement(By by ){
        Actions actions = new Actions(driver);
        actions.moveToElement(findElementWait(by)).build().perform();
    }

    public void navigateTo(String url){
        driver.navigate().to(url);
    }

}
