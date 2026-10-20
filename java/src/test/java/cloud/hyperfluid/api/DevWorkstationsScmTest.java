// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsScmTest {

    @Test
    void listDevScmRepositories() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"clone_url\":\"sample\",\"default_branch\":\"sample\",\"full_name\":\"sample\",\"html_url\":\"sample\",\"private\":true,\"updated_at\":\"sample\"}]");
        mock.client
                .devWorkstationsScm()
                .listDevScmRepositories(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"),
                mock.requests);
    }

    @Test
    void listScmRepositories() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"clone_url\":\"sample\",\"default_branch\":\"sample\",\"full_name\":\"sample\",\"html_url\":\"sample\",\"private\":true,\"updated_at\":\"sample\"}]");
        mock.client
                .devWorkstationsScm()
                .listScmRepositories(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"),
                mock.requests);
    }
}
