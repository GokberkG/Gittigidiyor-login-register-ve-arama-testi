package org.test;

import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.test.driver.Driver;
import org.test.login.Login;
import org.test.register.Register;
import org.test.search.Search;

/**
 * Unit test for simple App.
 */
public class AppTest extends Driver
{
    /**
     * Rigorous Test :-)
     */

    @Test
    public void ValidLogin(){
        Login login = new Login();
        login.ValidLogin("denemetest1234@gmail.com","denemetest1234");
    }

    @Test
    public void InvalidLogin() {

        Login login = new Login();
        login.InValidLogin("denemetest","wrongdeneme");
    }
    @Test
    public void InvalidRegister() {
        Register register = new Register();
        register.InvalidRegister("Denemetest");
    }


    @Test
    public void ValidSearch() {
        Search search = new Search();
        search.ValidSearch("Bilgisayar");
    }

    @Test
    public void InValidSearch() {
        Search search = new Search();
        search.InValidSearch("?????????");
    }

}
