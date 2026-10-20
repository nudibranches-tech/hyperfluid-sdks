// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsTerminalsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        mock.client
                .devWorkstations()
                .terminals()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstations()
                .terminals()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        mock.client
                .devWorkstations()
                .terminals()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RenameTerminalRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/terminals/name"),
                mock.requests);
    }
}
