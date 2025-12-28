package API.Test;

import API.EndPoint.UserEndPoint;
import API.PayLoad.User;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class UserTest {
    Faker faker;
    User user;
    public Logger logger;
    @BeforeClass
    public void testCreateUser() {
        faker = new Faker();
        user = new User();

        user.setUserid(faker.number().numberBetween(1,1000));
        user.setUsername(faker.name().username());
        user.setFirstName(faker.name().firstName());
        user.setLastName(faker.name().lastName());
        user.setEmail(faker.internet().safeEmailAddress());
        user.setPassword(faker.internet().password(5,10));
        user.setPhone(faker.phoneNumber().cellPhone());
        // Test code for creating a user

        logger = LogManager.getLogger(this.getClass());
    }

    @Test(priority = 1)
    public void testPostUser(){
        logger.info("Creating user with username: "+user.getUsername());

        Response response = UserEndPoint.createUser(user);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);

        logger.info("User created successfully with username: "+user.getUsername());

    }


    @Test(priority = 2)
    public void testGetUser(){
        logger.info("Fetching user with username: "+user.getUsername());
        System.out.println("Username is: "+user.getUsername());
        Response response= UserEndPoint.getUser(user.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);


    }

    @Test(enabled = false)
    public void testUpdateUser(){
        logger.info("Updating user with username: "+user.getUsername());
        user.setFirstName(faker.name().firstName());
        user.setLastName(faker.name().lastName());
        user.setEmail(faker.internet().safeEmailAddress());
        System.out.println("Updated First Name: "+user.getFirstName());
        System.out.println("Updated Last Name: "+user.getLastName());
        System.out.println("Updated Email: "+user.getEmail());

        Response response= UserEndPoint.updateUser(user.getUsername(),user);
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);

        logger.info("User updated successfully with username: "+user.getUsername());

        //Checking data after update
        Response responseAfterUpdate= UserEndPoint.getUser(user.getUsername());
        responseAfterUpdate.then().log().all();
        Assert.assertEquals(responseAfterUpdate.getStatusCode(),200);
        Assert.assertEquals(responseAfterUpdate.path("firstName"),user.getFirstName());
        Assert.assertEquals(responseAfterUpdate.path("lastName"),user.getLastName());
        Assert.assertEquals(responseAfterUpdate.path("email"),user.getEmail());

    }

    @Test(priority = 4)
    public void testDeleteUser(){
        logger.info("Deleting user with username: "+user.getUsername());
        Response response= UserEndPoint.deleteUser(user.getUsername());
        response.then().log().all();
        Assert.assertEquals(response.getStatusCode(),200);

        //Checking data after delete
        Response responseAfterDelete= UserEndPoint.getUser(user.getUsername());
        responseAfterDelete.then().log().all();
        logger.info("Deleting user with username: "+user.getUsername());
       // Assert.assertEquals(responseAfterDelete.getStatusCode(),404);

    }
}
