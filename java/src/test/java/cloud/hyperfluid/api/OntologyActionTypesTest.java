// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OntologyActionTypesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .ontology()
                .actionTypes()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .actionTypes()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateActionTypeRequest.class,
                                "{\"api_name\":\"sample\",\"display_name\":\"sample\",\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"operation\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .actionTypes()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .ontology()
                .actionTypes()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .actionTypes()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateActionTypeRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void execute() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action_type_id\":\"00000000-0000-0000-0000-000000000000\",\"executed\":true,\"message\":\"sample\",\"operation\":\"sample\"}");
        mock.client
                .ontology()
                .actionTypes()
                .execute(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ExecuteActionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute"),
                mock.requests);
    }
}
