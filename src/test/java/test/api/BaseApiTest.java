package test.api;

import org.api.Utils;
import org.api.data.acoount.UserSend;
import org.api.data.bookstore.Shop;
import org.api.sender.SendRequest;
import test.BaseTest;

public class BaseApiTest extends BaseTest {
    //Data object
    protected UserSend user;
    protected Shop shop;


    //Api sender
    protected SendRequest sendRequest = new SendRequest();

    //Api utils
    protected Utils utils = new Utils();
}
