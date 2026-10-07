// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VerifySignupRequestTest {

    @Test
    void verifySignupRequest() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .verifySignupRequest()
                .verifySignupRequest(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.VerifySignupRequestBody.class,
                                "{\"code\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/signup-requests/3fa85f64-5717-4562-b3fc-2c963f66afa6/verify"),
                mock.requests);
    }
}
