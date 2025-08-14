package org.test.search;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.test.method.Method;

public class Search {
    Method method;
    public Search(){
        method = new Method();
    }

   public void ValidSearch(String searchinsite){
        method.navigateTo("https://www.gittigidiyor.com/");
       Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("input[name=\"k\"]"),20));
       Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("input[name=\"k\"]"),20));
        method.sendKeys(By.cssSelector("input[name=\"k\"]"),searchinsite);
       Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("button[type=\"submit\"]"),20));
       Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("button[type=\"submit\"]"),20));
        method.click(By.cssSelector("button[type=\"submit\"]"));
   }
    public void InValidSearch(String searchinsite){
        method.navigateTo("https://www.gittigidiyor.com/");
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("input[name=\"k\"]"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("input[name=\"k\"]"),20));
        method.sendKeys(By.cssSelector("input[name=\"k\"]"),searchinsite);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("button[type=\"submit\"]"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("button[type=\"submit\"]"),20));
        method.click(By.cssSelector("button[type=\"submit\"]"));
        Assert.assertEquals("0 adet ürün bulundu.",method.getText(By.cssSelector("div[data-cy=\"no_result_container\"]")));
    }

}
