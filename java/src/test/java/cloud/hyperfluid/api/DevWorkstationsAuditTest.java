// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAuditTest {

    @Test
    void retrieveDevWorkstationAudit() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"agent_requests_recorded\":false,\"file_access_recorded\":true,\"preview_posture\":\"record\",\"recording\":true,\"terminal_commands_recorded\":true}");
        mock.client
                .devWorkstationsAudit()
                .retrieveDevWorkstationAudit(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAuditTranscript() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"actor\":\"00000000-0000-0000-0000-000000000000\",\"event\":{\"alpha\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}},\"id\":\"00000000-0000-0000-0000-000000000000\",\"recorded_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .devWorkstationsAudit()
                .listDevWorkstationAuditTranscript(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/audit/transcript"),
                mock.requests);
    }
}
