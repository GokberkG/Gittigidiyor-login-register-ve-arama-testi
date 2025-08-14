package org.test.register;

import org.junit.Assert;
import org.test.method.Method;
import org.openqa.selenium.By;
public class Register {
    Method method;


    public Register(){
        method=new Method();
    }


    public  void InvalidRegister(String info){
        method.navigateTo("https://www.gittigidiyor.com/kayit-ol");
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("input[class=\"gg-d-24\"][name=\"name\"]"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("input[class=\"gg-d-24\"][name=\"name\"]"),20));
        method.sendKeys(By.cssSelector("input[class=\"gg-d-24\"][name=\"name\"]"),info);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("input[class=\"gg-d-24\"][name=\"surname\"]"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("input[class=\"gg-d-24\"][name=\"surname\"]"),20));
        method.sendKeys(By.cssSelector("input[class=\"gg-d-24\"][name=\"surname\"]"),info);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("input[class=\"gg-d-24\"][name=\"email\"]"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("input[class=\"gg-d-24\"][name=\"email\"]"),20));
        method.sendKeys(By.cssSelector("input[class=\"gg-d-24\"][name=\"email\"]"),info);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("pwdField"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("pwdField"),20));
        method.sendKeys(By.id("pwdField"),info);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.cssSelector("input[class=\"telephone-number PassTxt gg-d-24\"]"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.cssSelector("input[class=\"telephone-number PassTxt gg-d-24\"]"),20));
        method.sendKeys(By.cssSelector("input[class=\"telephone-number PassTxt gg-d-24\"]"),info);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("SubmitForm"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("SubmitForm"),20));
        method.click(By.id("SubmitForm"));


    }

}
