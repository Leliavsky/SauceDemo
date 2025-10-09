package core;

public class TestData {

    // Checkout data
    public static final String FIRST_NAME = "Antony";
    public static final String LAST_NAME = "Hopkins";
    public static final String POSTAL_CODE = "12345";
    public static final String EXPECTED_MESSAGE = "THANK YOU FOR YOUR ORDER";
    public static final int ITEMS_NUMBER = 1;

    // Login data
    public static final String VALID_USERNAME = "standard_user";
    public static final String VALID_PASSWORD = "secret_sauce";
    public static final String INVALID_USERNAME = "invalid_user";
    public static final String WRONG_PASSWORD = "wrong_password";
    public static final String LOCKED_USER = "locked_out_user";

    // --- Login error messages ---
    public static final String INVALID_CREDENTIALS_ERROR =
            "Epic sadface: Username and password do not match any user in this service";
    public static final String LOCKED_CREDENTIALS_ERROR =
            "Epic sadface: Sorry, this user has been locked out.";

    // --- API test data ---
    public static final String BASE_URI = "https://reqres.in/api";
    public static final String API_KEY = "reqres-free-v1";

    // Endpoints
    public static final String USERS_ENDPOINT = "/users";

    // Test data for POST
    public static final String USER_NAME = "morpheus";
    public static final String USER_JOB = "leader";

    // Expected status codes
    public static final int STATUS_OK = 200;
    public static final int STATUS_CREATED = 201;
}
