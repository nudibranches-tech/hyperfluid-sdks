// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OntologyPropertiesTest {

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .ontology()
                .properties()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":false,\"is_title\":true,\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .properties()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdatePropertyDefinitionRequest.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
