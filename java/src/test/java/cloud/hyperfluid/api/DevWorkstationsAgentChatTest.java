// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAgentChatTest {

    @Test
    void listDevWorkstationAgentCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"default_system_prompt\":\"sample\",\"description\":\"sample\",\"id\":\"sample\",\"layout\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentFiles() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "[{\"name\":\"sample\",\"path\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentFiles(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentModels() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"id\":\"sample\",\"label\":\"sample\",\"provider\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentModels(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentModes() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"description\":\"sample\",\"mode\":\"sample\",\"name\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentModes(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes"),
                mock.requests);
    }

    @Test
    void listDevWorkstationAgentPermissions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"action\":\"sample\",\"id\":\"sample\",\"resources\":[\"sample\"],\"session_id\":\"sample\"}]");
        mock.client
                .devWorkstationsAgentChat()
                .listDevWorkstationAgentPermissions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions"),
                mock.requests);
    }
}
