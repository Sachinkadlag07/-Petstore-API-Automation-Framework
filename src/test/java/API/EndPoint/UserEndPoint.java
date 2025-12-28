package API.EndPoint;

import API.PayLoad.User;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserEndPoint {

   public static Response createUser(User payload){

       Response response= given()
               .contentType("application/json")
               .body(payload)
               .when()
               .post(Roots.postUserURL);


       return response;

    }

    public static Response getUser(String username) {

        Response response = given()
                .contentType("application/json")
                .pathParam("username", username)
                .when()
                .get(Roots.getUserURL);

        return response;
    }

    public static Response updateUser(String Username, User payload) {

        Response response = given()
                .contentType("application/json")
                .pathParam("username", Username)
                .body(payload)
                .when()
                .put(Roots.updateUserURL);

        return response;
    }

    public static Response deleteUser(String username) {

        Response response = given()
                .contentType("application/json")
                .pathParam("username", username)
                .when()
                .delete(Roots.deleteUserURL);

        return response;
    }
}
