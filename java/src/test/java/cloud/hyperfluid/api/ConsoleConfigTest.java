// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ConsoleConfigTest {

    @Test
    void retrieveConfig() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"app_version\":\"sample\",\"bifrost_api_url\":\"sample\",\"bifrost_sql_endpoint\":\"sample\",\"ceph_zones\":[{\"id\":\"sample\",\"name\":\"sample\"}],\"console_base_domain\":\"sample\",\"console_public_url\":\"sample\",\"console_service_account_client_id\":\"sample\",\"feature_flags\":[\"sapience_resources_enabled\"],\"llm_gateway_public_url\":\"sample\",\"managed_mail\":{\"enabled\":true},\"oidc_base_url\":\"sample\",\"oidc_expected_audiences\":[\"sample\"],\"sapience_api_url\":\"sample\"}");
        mock.client.consoleConfig().retrieveConfig();
        assertEquals(List.of("GET /api/v1/config"), mock.requests);
    }
}
