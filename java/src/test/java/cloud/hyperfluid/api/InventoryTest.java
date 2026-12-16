// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class InventoryTest {

    @Test
    void retrieveOrganizationOverview() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"attention\":[{\"id\":\"sample\",\"kind\":\"nextflow\",\"name\":\"sample\",\"status\":\"running\"}],\"attention_total\":9007199254740993,\"counts\":[{\"failing\":9007199254740993,\"in_progress\":9007199254740993,\"kind\":\"forgejo_runner\",\"running\":9007199254740993,\"stopped\":-9007199254740993,\"unknown\":-9007199254740993}],\"created_this_week\":9007199254740993,\"environments\":[{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"slug\":\"sample\"}],\"organization_has_environments\":true,\"recent\":[{\"at\":\"2024-03-15T10:30:45.123+02:00\",\"id\":\"sample\",\"kind\":\"compute_dock\",\"name\":\"sample\"}]}");
        mock.client
                .inventory()
                .retrieveOrganizationOverview(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/overview"),
                mock.requests);
    }

    @Test
    void listOrganizationResources() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"id\":\"sample\",\"kind\":\"pipeline\",\"name\":\"sample\",\"owner_is_me\":true,\"status\":\"failing\"}],\"kinds\":[\"container_app\"],\"page\":-9007199254740993,\"per_page\":9007199254740993,\"total\":-9007199254740993}");
        mock.client
                .inventory()
                .listOrganizationResources(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources"),
                mock.requests);
    }
}
