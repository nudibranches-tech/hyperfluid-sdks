// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OrgsDataDocksTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"description\":\"sample\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"host\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":{\"type\":\"TrinoInternal\",\"content\":{\"worker_replicas\":123456789}},\"name\":\"sample\",\"port\":-2147483648,\"refresh_interval\":-2147483648,\"service_account_id\":\"sample\",\"service_account_secret\":\"sample\",\"slug\":\"sample\",\"status\":\"Offline\",\"token_issuer_endpoint\":\"sample\"}]");
        mock.client
                .orgs()
                .dataDocks()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks"),
                mock.requests);
    }

    @Test
    void refresh() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"message\":\"sample\",\"refreshed_count\":123456789,\"total_count\":-2147483648}");
        mock.client
                .orgs()
                .dataDocks()
                .refresh(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/data-docks/refresh"),
                mock.requests);
    }
}
