// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AgentVerdictsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"active\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"evidence\":{\"rule\":\"looping_agent\",\"count\":123456789,\"fingerprint\":\"sample\",\"threshold\":-123456789,\"window_end\":\"2024-03-15T10:30:45.123+02:00\",\"window_start\":\"2023-12-31T23:59:59.999-05:30\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"rule\":\"looping_agent\",\"service_account_id\":\"00000000-0000-0000-0000-000000000000\"}]");
        mock.client
                .agentVerdicts()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts"),
                mock.requests);
    }

    @Test
    void lift() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"active\":false,\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"evidence\":{\"rule\":\"looping_agent\",\"count\":123456789,\"fingerprint\":\"sample\",\"threshold\":-123456789,\"window_end\":\"2024-03-15T10:30:45.123+02:00\",\"window_start\":\"2023-12-31T23:59:59.999-05:30\"},\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"rule\":\"looping_agent\",\"service_account_id\":\"00000000-0000-0000-0000-000000000000\"}");
        mock.client
                .agentVerdicts()
                .lift(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.LiftAgentVerdictBody.class,
                                "{\"reason\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent-verdicts/3fa85f64-5717-4562-b3fc-2c963f66afa6/lift"),
                mock.requests);
    }
}
