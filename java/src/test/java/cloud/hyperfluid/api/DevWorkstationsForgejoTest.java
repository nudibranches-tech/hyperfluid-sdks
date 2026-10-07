// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsForgejoTest {

    @Test
    void listDevForgejoRepositories() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"clone_url\":\"sample\",\"default_branch\":\"sample\",\"full_name\":\"sample\"}]");
        mock.client
                .devWorkstationsForgejo()
                .listDevForgejoRepositories(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories"),
                mock.requests);
    }

    @Test
    void listDevForgejoRepositoryBranches() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        mock.client
                .devWorkstationsForgejo()
                .listDevForgejoRepositoryBranches(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "owner",
                        "name");
        assertEquals(
                List.of(
                        "GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/owner/name/branches"),
                mock.requests);
    }
}
