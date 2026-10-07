// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DevWorkstationsPreviewProxyTest {

    @Test
    void authorizePreview() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{}");
        mock.client
                .devWorkstationsPreviewProxy()
                .authorizePreview(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), 1);
        assertEquals(
                List.of(
                        "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1"),
                mock.requests);
    }
}
