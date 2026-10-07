// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CreateSignupRequestTest {

    @Test
    void createSignupRequest() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .createSignupRequest()
                .createSignupRequest(
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateSignupRequestBody.class,
                                "{\"email\":\"alice@example.com\",\"intended_use\":\"production\",\"requested_size\":\"s\",\"requester_kind\":\"company\",\"use_case\":\"sample\"}"));
        assertEquals(List.of("POST /api/v1/signup-requests"), mock.requests);
    }
}
