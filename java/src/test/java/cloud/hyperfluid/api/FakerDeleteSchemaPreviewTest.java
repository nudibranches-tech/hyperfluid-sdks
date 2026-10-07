// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FakerDeleteSchemaPreviewTest {

    @Test
    void deletePreviewDataContainerFakerSchema() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"crd_present\":false,\"downstream\":[{\"kind\":\"sample\",\"name\":\"sample\"}],\"fqn\":\"sample\",\"short_name\":\"sample\",\"warnings\":[{\"message\":\"sample\",\"severity\":\"warning\"}]}");
        mock.client
                .fakerDeleteSchemaPreview()
                .deletePreviewDataContainerFakerSchema(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/data-containers/faker/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/3fa85f64-5717-4562-b3fc-2c963f66afa6/delete-preview"),
                mock.requests);
    }
}
