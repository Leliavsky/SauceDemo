package api;

import core.BaseApiTest;
import core.FileUtils;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

import static core.TestData.*;
import static org.hamcrest.Matchers.*;

@Epic("API User Management")
@Feature("User CRUD Operations")
public class ApiTest extends BaseApiTest {

    @Test(description = "Verify GET list of users returns 200 and contains non-empty data")
    @Story("List Users")
    public void getListOfUsers() {
        performGetAndValidate(USERS_ENDPOINT, Map.of(
                "data", not(empty())
        ));
    }

    @DataProvider(name = "userIds")
    public Object[][] userData() {
        return new Object[][]{
                {2, 2, "@reqres.in"},
                {3, 3, "@reqres.in"},
                {4, 4, "@reqres.in"}
        };
    }

    @Test(dataProvider = "userIds", description = "Verify GET single user returns 200 with correct id and email format for multiple users")
    @Story("Retrieve Single User")
    public void getSingleUserParameterized(Integer userId, Integer expectedId, String emailDomain) {
        performGetAndValidate(USERS_ENDPOINT + "/" + userId, Map.of(
                "data.id", equalTo(expectedId),
                "data.email", containsString(emailDomain)
        ));
    }

    @Test(description = "Verify POST user creation returns 201 with generated id, createdAt and echoes name/job")
    @Story("Create User")
    public void createUser() {
        String requestBody = FileUtils.readJsonFromFile("json/create_user.json");

        performPostAndValidate(USERS_ENDPOINT, requestBody, Map.of(
                "name", equalTo(USER_NAME),
                "job", equalTo(USER_JOB),
                "id", notNullValue(),
                "createdAt", notNullValue()
        ));
    }
}