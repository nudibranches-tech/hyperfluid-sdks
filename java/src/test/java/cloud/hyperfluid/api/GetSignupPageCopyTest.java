// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class GetSignupPageCopyTest {

    @Test
    void retrieveSignupPageCopy() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"bundles\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"locale\":\"sample\"}");
        mock.client.getSignupPageCopy().retrieveSignupPageCopy("locale");
        assertEquals(List.of("GET /api/v1/signup-page-copy/locale"), mock.requests);
    }
}
