// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class GetSignupPageSettingsTest {

    @Test
    void listSignupPageSettings() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"background_intensity\":-2147483648,\"intended_use_mode\":\"optional\",\"intended_use_options\":[{\"key\":\"sample\",\"label\":\"sample\"}],\"partner_logo_urls\":[\"sample\"],\"requester_kind_mode\":\"required\",\"requester_kind_options\":[{\"asks_org_name\":true,\"key\":\"sample\",\"label\":\"sample\"}],\"size_options\":[{\"description\":\"sample\",\"key\":\"sample\",\"title\":\"sample\"}],\"use_case_mode\":\"hidden\"}");
        mock.client.getSignupPageSettings().listSignupPageSettings();
        assertEquals(List.of("GET /api/v1/signup-page-settings"), mock.requests);
    }
}
