package org.test.login;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.test.method.Method;

public class Login {
    Method method;

    public Login(){
        method=new Method();
    }

    public void ValidLogin(String username,String password){
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("L-UserNameField"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("L-UserNameField"),20));
        method.sendKeys(By.id("L-UserNameField"),username);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("L-PasswordField"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("L-PasswordField"),20));
        method.sendKeys(By.id("L-PasswordField"),password);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("gg-login-enter"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("gg-login-enter"),20));
        method.click(By.id("gg-login-enter"));
    }

    public void InValidLogin(String username,String password){
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("L-UserNameField"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("L-UserNameField"),20));
        method.sendKeys(By.id("L-UserNameField"),username);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("L-PasswordField"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("L-PasswordField"),20));
        method.sendKeys(By.id("L-PasswordField"),password);
        Assert.assertTrue("Element görünür değil",method.isElementVisible(By.id("gg-login-enter"),20));
        Assert.assertTrue("Element tıklanabilir değil",method.isElementClickable(By.id("gg-login-enter"),20));
        method.click(By.id("gg-login-enter"));
    }
}
