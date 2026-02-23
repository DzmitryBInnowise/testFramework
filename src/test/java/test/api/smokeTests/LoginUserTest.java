package test.api.smokeTests;

import io.restassured.response.Response;
import org.api.data.acoount.UserSend;
import org.api.data.bookstore.Shop;
import org.api.url.RequestUrls;
import org.testng.Assert;
import org.testng.annotations.Test;
import test.api.BaseApiTest;

public class LoginUserTest extends BaseApiTest {

    @Test
    public void userTest(){
        user = new UserSend();
        user.setFirstName("First");
        user.setLastName("Last");
        Response response = sendRequest.sendPost("demoqa.com" + RequestUrls.userEndpoint, user.toString());
        Assert.assertEquals(response.getStatusCode(), 200);
        //TODO: response asserts

        shop = new Shop();
        shop.setAddress("address");
        Response response1 = sendRequest.sendPost("demoqa.com" + RequestUrls.shopEndpoint, shop.toString());
        Assert.assertEquals(response1.getStatusCode(), 200);
        //TODO: response asserts
    }
}
