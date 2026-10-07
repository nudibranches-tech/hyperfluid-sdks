// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class SapienceResourcesTest {

    @Test
    void listOrganizationSapienceGpuResources() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"nodes\":[{\"allocatable\":-123456789,\"allocated\":-2147483648,\"capacity\":2147483647,\"consumers\":[{\"gpu_count\":123456789,\"redacted\":true}],\"free\":-2147483648,\"gpu_resource_key\":\"sample\",\"node_name\":\"sample\",\"schedulable\":false,\"taints\":[\"sample\"]}],\"summary\":{\"allocated\":-123456789,\"free\":-123456789,\"node_count\":-123456789,\"product_models\":[\"sample\"],\"schedulable_count\":2147483647,\"total\":123456789}}");
        mock.client
                .sapienceResources()
                .listOrganizationSapienceGpuResources(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/sapience/gpu-resources"),
                mock.requests);
    }
}
