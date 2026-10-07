// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class CiRunnersTest {

    @Test
    void listRunnerFlavors() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"custom_bounds\":{\"cpu_max\":\"sample\",\"cpu_min\":\"sample\",\"disk_max\":\"sample\",\"disk_min\":\"sample\",\"memory_max\":\"sample\",\"memory_min\":\"sample\"},\"default_flavor\":\"c2\",\"flavors\":[{\"flavor\":\"c2\",\"resources\":{\"dind_cpu\":\"sample\",\"dind_memory\":\"sample\",\"disk\":\"sample\",\"runner_cpu\":\"sample\",\"runner_memory\":\"sample\"}}]}");
        mock.client.ciRunners().listRunnerFlavors();
        assertEquals(List.of("GET /api/v1/ci/runner-flavors"), mock.requests);
    }
}
