// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsFilesFileTest {

    @Test
    void update() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"hash\":\"sample\"}");
        mock.client
                .devWorkstationsFiles()
                .file()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.WriteFileRequest.class,
                                "{\"content\":\"sample\",\"path\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file"),
                mock.requests);
    }

    @Test
    void move() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .devWorkstationsFiles()
                .file()
                .move(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.MoveWorkstationPathRequest.class,
                                "{\"from\":\"sample\",\"to\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/file/move"),
                mock.requests);
    }
}
