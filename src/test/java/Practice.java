import com.fasterxml.jackson.databind.util.JSONPObject;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.HashMap;


import static io.restassured.RestAssured.*;

public class Practice {


    static String BaseURl=ConfigManager.getBaseURl();
    public static String otp;

    public static String token;
    public static void main(String[] args) {


               // generateOTP();
               // authenticateOTP();
                //profile();

       checkGenerateOTpWithPOJoPayload();


    }


    public static void checkGenerateOTpWithPOJoPayload(){

        POJO ne=new POJO();
        ne.setPhoneNumber("9300000001");
        ne.setPurpose("login");

        Response res = given()
                .contentType("application/json")
                .body(ne)

                .when()
                .post(BaseURl+"api/v1/otp/generate");

        System.out.println(res.asPrettyString());
        ConfigManager.setOTP(res.jsonPath().getString("data.otp"));

        System.out.println(ConfigManager.getOTP());

    }

    public static void generateOTP(){
        //String Base="";

       HashMap h=new HashMap();
       h.put("phoneNumber","9300000001");
        h.put("purpose","login");


        String requestBody = """
             {
          "phoneNumber": "9300000001",
             "purpose":"login"
  
              }""";

       Response res = given()
                .contentType("application/json")
                .body(h)

                .when()
                .post(BaseURl+"v1/otp/generate");


       otp=res.jsonPath().getString("data.otp");

       System.out.println(res.asPrettyString());
    }
    public static void authenticateOTP(){


        String requestBody = """
             {
          "phoneNumber": "9300000001",
           "otp":"%s"
  
              }""".formatted(otp);

        Response res = given()
                .contentType("application/json")
                .body(requestBody)

                .when()
                .post(BaseURl+"v1/otp/authenticate");


        token=res.jsonPath().getString("data.accessToken");

        System.out.println("AccessToken for the user: "+token);
    }

    public static void profile(){


        given()
                .contentType("application/json")
                .auth().oauth2(token)
                .when()
                .get(BaseURl+"v1/buyer/addresses")
                .then().log().all();


        //otp=res.jsonPath().getString("data.otp");


}
}