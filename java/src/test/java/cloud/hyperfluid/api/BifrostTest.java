// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class BifrostTest {

    @Test
    void listFeatures() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"full_text_search_enabled\":false,\"graphql_enabled\":true,\"mcp_enabled\":false,\"openapi_enabled\":true,\"postgresql_enabled\":false,\"vector_search_enabled\":true}");
        mock.client.bifrost().listFeatures();
        assertEquals(List.of("GET /api/v1/bifrost/features"), mock.requests);
    }

    @Test
    void retrieveInfo() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"graphql_url_template\":\"sample\",\"pgwire_endpoint\":\"sample\",\"rest_url\":\"sample\"}");
        mock.client.bifrost().retrieveInfo();
        assertEquals(List.of("GET /api/v1/bifrost/info"), mock.requests);
    }
}
