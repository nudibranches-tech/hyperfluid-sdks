// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsAiTest {

    @Test
    void editDevWorkstation() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"edited_code\":\"sample\",\"model\":\"sample\"}");
        mock.client
                .devWorkstationsAi()
                .editDevWorkstation(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AiEditRequest.class,
                                "{\"instruction\":\"sample\",\"selection\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai/edit"),
                mock.requests);
    }
}
