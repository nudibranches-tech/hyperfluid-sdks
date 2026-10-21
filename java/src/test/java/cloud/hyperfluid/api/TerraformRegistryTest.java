// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TerraformRegistryTest {

    @Test
    void listProviderVersions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"versions\":[{\"platforms\":[{\"arch\":\"sample\",\"os\":\"sample\"}],\"protocols\":[\"sample\"],\"version\":\"sample\"}]}");
        mock.client.terraformRegistry().listProviderVersions("namespace", "provider_type");
        assertEquals(List.of("GET /v1/providers/namespace/provider_type/versions"), mock.requests);
    }
}
