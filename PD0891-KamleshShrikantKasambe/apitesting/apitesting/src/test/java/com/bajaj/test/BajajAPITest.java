package com.bajaj.test;

import static io.restassured.RestAssured.given;

import org.junit.jupiter.api.*;

import io.restassured.RestAssured;
import io.restassured.response.Response;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BajajAPITest {
    
    private static final String ROLL_NUMBER = "250841220076";
    private static final String BASE_URL = "http://localhost:8080/automation-campus/disabled/create/user";
    
    private static int testsPassed = 0;
    private static int testsFailed = 0;
    
    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = BASE_URL;
        System.out.println("BAJAJ API TEST SUITE");
        System.out.println("Testing against: " + BASE_URL);
    }
    
    @AfterAll
    public static void tearDown() {
        System.out.println("TEST SUMMARY");
        System.out.println("Tests Passed: " + testsPassed);
        System.out.println("Tests Failed: " + testsFailed);
        System.out.println("Total Tests: " + (testsPassed + testsFailed));
    }
    
    private static long generatePhoneNumber() {
        return 9000000000L + (long)(Math.random() * 1000000000L);
    }
    
    private static String generateEmail() {
        return "test" + System.currentTimeMillis() + "@example.com";
    }
    
    private static String createUserJson(String firstName, String lastName, long phoneNumber, String email) {
        return String.format(
            "{\"firstName\":\"%s\",\"lastName\":\"%s\",\"phoneNumber\":%d,\"emailId\":\"%s\"}",
            firstName, lastName, phoneNumber, email
        );
    }
    
    private Response sendRequest(String jsonBody) {
        return given()
                .header("roll-number", ROLL_NUMBER)
                .header("Content-Type", "application/json")
                .header("Cookie", "isUserLoggedIn=true")
                .body(jsonBody)
                .post();
    }
    
    // POSITIVE TEST CASES
    
    @Test
    @Order(1)
    public void createValidUser() {
        System.out.println("\n🧪 Test 1: Create Valid User");
        try {
            String jsonBody = createUserJson("Rajesh", "Kumar", generatePhoneNumber(), generateEmail());
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 201 || response.statusCode() == 200) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 201/200, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(2)
    public void createUserWithMinimumData() {
        System.out.println("\n🧪 Test 2: Create User With Minimum Data");
        try {
            String jsonBody = createUserJson("A", "B", generatePhoneNumber(), generateEmail());
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 201 || response.statusCode() == 200) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    // HEADER VALIDATION 
    
    @Test
    @Order(3)
    public void missingRollNumberHeader() {
        System.out.println("\n🧪 Test 3: Missing Roll Number Header");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), generateEmail());
            Response response = given()
                    .header("Content-Type", "application/json")
                    .header("Cookie", "isUserLoggedIn=true")
                    .body(jsonBody)
                    .post();
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 401) {
                System.out.println("✅ PASS - Got expected 401");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 401, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(4)
    public void missingContentTypeHeader() {
        System.out.println("\n🧪 Test 4: Missing Content-Type Header");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), generateEmail());
            Response response = given()
                    .header("roll-number", ROLL_NUMBER)
                    .header("Cookie", "isUserLoggedIn=true")
                    .body(jsonBody)
                    .post();
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400 || response.statusCode() == 415) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(5)
    public void wrongContentTypeHeader() {
        System.out.println("\n🧪 Test 5: Wrong Content-Type Header");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), generateEmail());
            Response response = given()
                    .header("roll-number", ROLL_NUMBER)
                    .header("Content-Type", "text/plain")
                    .header("Cookie", "isUserLoggedIn=true")
                    .body(jsonBody)
                    .post();
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 415) {
                System.out.println("✅ PASS - Got expected 415");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 415, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(6)
    public void missingCookieHeader() {
        System.out.println("\n🧪 Test 6: Missing Cookie Header");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), generateEmail());
            Response response = given()
                    .header("roll-number", ROLL_NUMBER)
                    .header("Content-Type", "application/json")
                    .body(jsonBody)
                    .post();
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 401 || response.statusCode() == 403) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    // REQUIRED FIELD VALIDATION
    
    @Test
    @Order(7)
    public void missingFirstName() {
        System.out.println("\n🧪 Test 7: Missing firstName");
        try {
            String jsonBody = String.format(
                "{\"lastName\":\"Doe\",\"phoneNumber\":%d,\"emailId\":\"%s\"}",
                generatePhoneNumber(), generateEmail()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(8)
    public void missingLastName() {
        System.out.println("\n🧪 Test 8: Missing lastName");
        try {
            String jsonBody = String.format(
                "{\"firstName\":\"John\",\"phoneNumber\":%d,\"emailId\":\"%s\"}",
                generatePhoneNumber(), generateEmail()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(9)
    public void missingPhoneNumber() {
        System.out.println("\n🧪 Test 9: Missing phoneNumber");
        try {
            String jsonBody = String.format(
                "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"emailId\":\"%s\"}",
                generateEmail()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(10)
    public void missingEmail() {
        System.out.println("\n🧪 Test 10: Missing emailId");
        try {
            String jsonBody = String.format(
                "{\"firstName\":\"John\",\"lastName\":\"Doe\",\"phoneNumber\":%d}",
                generatePhoneNumber()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(11)
    public void emptyRequestBody() {
        System.out.println("\n🧪 Test 11: Empty Request Body");
        try {
            Response response = sendRequest("{}");
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    //DUPLICATE VALIDATION
    
    @Test
    @Order(12)
    public void duplicatePhoneNumber() {
        System.out.println("\n🧪 Test 12: Duplicate Phone Number");
        try {
            long phone = generatePhoneNumber();
            String json1 = createUserJson("First", "User", phone, generateEmail());
            String json2 = createUserJson("Second", "User", phone, generateEmail());
            
            Response response1 = sendRequest(json1);
            Response response2 = sendRequest(json2);
            
            System.out.println("First request status: " + response1.statusCode());
            System.out.println("Second request status: " + response2.statusCode());
            
            if ((response1.statusCode() == 201 || response1.statusCode() == 200) && response2.statusCode() == 400) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(13)
    public void duplicateEmail() {
        System.out.println("\n🧪 Test 13: Duplicate Email");
        try {
            String email = generateEmail();
            String json1 = createUserJson("First", "User", generatePhoneNumber(), email);
            String json2 = createUserJson("Second", "User", generatePhoneNumber(), email);
            
            Response response1 = sendRequest(json1);
            Response response2 = sendRequest(json2);
            
            System.out.println("First request status: " + response1.statusCode());
            System.out.println("Second request status: " + response2.statusCode());
            
            if ((response1.statusCode() == 201 || response1.statusCode() == 200) && response2.statusCode() == 400) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    //PHONE NUMBER VALIDATION
    
    @Test
    @Order(14)
    public void shortPhoneNumber() {
        System.out.println("\n🧪 Test 14: Short Phone Number");
        try {
            String jsonBody = String.format(
                "{\"firstName\":\"Test\",\"lastName\":\"User\",\"phoneNumber\":%d,\"emailId\":\"%s\"}",
                999999L, generateEmail()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(15)
    public void longPhoneNumber() {
        System.out.println("\n🧪 Test 15: Long Phone Number");
        try {
            String jsonBody = String.format(
                "{\"firstName\":\"Test\",\"lastName\":\"User\",\"phoneNumber\":%d,\"emailId\":\"%s\"}",
                99999999999L, generateEmail()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(16)
    public void negativePhoneNumber() {
        System.out.println("\n🧪 Test 16: Negative Phone Number");
        try {
            String jsonBody = String.format(
                "{\"firstName\":\"Test\",\"lastName\":\"User\",\"phoneNumber\":%d,\"emailId\":\"%s\"}",
                -9000000000L, generateEmail()
            );
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    //EMAIL VALIDATION
    
    @Test
    @Order(17)
    public void invalidEmailWithoutAt() {
        System.out.println("\n🧪 Test 17: Invalid Email (No @)");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), "invalidemail.com");
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(18)
    public void invalidEmailWithoutDomain() {
        System.out.println("\n🧪 Test 18: Invalid Email (No Domain)");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), "test@");
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    //HTTP METHOD TESTS
    
    @Test
    @Order(19)
    public void getRequestInsteadOfPost() {
        System.out.println("\n🧪 Test 19: GET Instead of POST");
        try {
            Response response = given()
                    .header("roll-number", ROLL_NUMBER)
                    .header("Cookie", "isUserLoggedIn=true")
                    .get();
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 405 || response.statusCode() == 404) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(20)
    public void putRequestInsteadOfPost() {
        System.out.println("\n🧪 Test 20: PUT Instead of POST");
        try {
            String jsonBody = createUserJson("Test", "User", generatePhoneNumber(), generateEmail());
            Response response = given()
                    .header("roll-number", ROLL_NUMBER)
                    .header("Content-Type", "application/json")
                    .header("Cookie", "isUserLoggedIn=true")
                    .body(jsonBody)
                    .put();
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 405 || response.statusCode() == 404) {
                System.out.println("✅ PASS");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    //MALFORMED JSON
    
    @Test
    @Order(21)
    public void malformedJson() {
        System.out.println("\n🧪 Test 21: Malformed JSON");
        try {
            Response response = sendRequest("{invalid json}");
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(22)
    public void jsonArrayInsteadOfObject() {
        System.out.println("\n🧪 Test 22: JSON Array Instead of Object");
        try {
            Response response = sendRequest("[{\"firstName\":\"Test\",\"lastName\":\"User\"}]");
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400) {
                System.out.println("✅ PASS - Got expected 400");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL - Expected 400, got " + response.statusCode());
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    //SECURITY TESTS
    
    @Test
    @Order(23)
    public void sqlInjectionAttempt() {
        System.out.println("\n🧪 Test 23: SQL Injection Attempt");
        try {
            String jsonBody = createUserJson("'; DROP TABLE users; --", "User", generatePhoneNumber(), generateEmail());
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400 || response.statusCode() == 201) {
                System.out.println("✅ PASS - API handled safely");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
    
    @Test
    @Order(24)
    public void xssAttempt() {
        System.out.println("\n🧪 Test 24: XSS Attempt");
        try {
            String jsonBody = createUserJson("Test", "<script>alert('XSS')</script>", generatePhoneNumber(), generateEmail());
            Response response = sendRequest(jsonBody);
            System.out.println("Status: " + response.statusCode());
            
            if (response.statusCode() == 400 || response.statusCode() == 201) {
                System.out.println("✅ PASS - API handled safely");
                testsPassed++;
            } else {
                System.out.println("❌ FAIL");
                testsFailed++;
            }
        } catch (Exception e) {
            System.out.println("❌ FAIL - " + e.getMessage());
            testsFailed++;
        }
    }
}