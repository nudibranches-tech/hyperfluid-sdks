// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OntologyTest {

    @Test
    void listActionTypes() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .ontology()
                .listActionTypes(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types"),
                mock.requests);
    }

    @Test
    void createActionType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .createActionType(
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
    void retrieveActionType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .retrieveActionType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteActionType() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .ontology()
                .deleteActionType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateActionType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"operation\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"parameters\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"property_api_name\":\"sample\"}],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .updateActionType(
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
    void executeActionType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"action_type_id\":\"00000000-0000-0000-0000-000000000000\",\"executed\":true,\"message\":\"sample\",\"operation\":\"sample\"}");
        mock.client
                .ontology()
                .executeActionType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ExecuteActionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/action-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/execute"),
                mock.requests);
    }

    @Test
    void apply() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"link_types_created\":-9007199254740993,\"link_types_skipped\":9007199254740993,\"object_types_created\":-9007199254740993,\"object_types_skipped\":9007199254740993,\"properties_created\":-9007199254740993,\"properties_skipped\":9007199254740993}");
        mock.client
                .ontology()
                .apply(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ApplyOntologyProposalRequest.class,
                                "{\"catalog\":\"sample\",\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"proposal\":{\"object_types\":[{\"api_name\":\"sample\",\"backing_table\":\"sample\",\"display_name\":\"sample\",\"primary_key_column\":\"sample\",\"properties\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"source_column\":\"sample\"}]}]},\"schema\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/apply"),
                mock.requests);
    }

    @Test
    void assistant() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"answer\":\"sample\"}");
        mock.client
                .ontology()
                .assistant(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AssistantRequest.class,
                                "{\"question\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/assistant"),
                mock.requests);
    }

    @Test
    void generate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"object_types\":[{\"api_name\":\"sample\",\"backing_table\":\"sample\",\"display_name\":\"sample\",\"primary_key_column\":\"sample\",\"properties\":[{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"source_column\":\"sample\"}]}]}");
        mock.client
                .ontology()
                .generate(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.GenerateOntologyRequest.class,
                                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(
                List.of("POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/generate"),
                mock.requests);
    }

    @Test
    void listLinkTypes() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]");
        mock.client
                .ontology()
                .listLinkTypes(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"),
                mock.requests);
    }

    @Test
    void createLinkType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .ontology()
                .createLinkType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateLinkTypeRequest.class,
                                "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"display_name\":\"sample\",\"source_object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"target_object_type_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types"),
                mock.requests);
    }

    @Test
    void retrieveLinkType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .ontology()
                .retrieveLinkType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteLinkType() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .ontology()
                .deleteLinkType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateLinkType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"cardinality\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"source_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"target_object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .ontology()
                .updateLinkType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateLinkTypeRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/link-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listObjectTypes() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]");
        mock.client
                .ontology()
                .listObjectTypes(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"),
                mock.requests);
    }

    @Test
    void createObjectType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .createObjectType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateObjectTypeRequest.class,
                                "{\"api_name\":\"sample\",\"display_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types"),
                mock.requests);
    }

    @Test
    void retrieveObjectType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"object_type\":{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"display_name\":\"sample\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"},\"properties\":[{\"api_name\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":true,\"is_title\":true,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .ontology()
                .retrieveObjectType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteObjectType() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .ontology()
                .deleteObjectType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateObjectType() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"creator_id\":\"00000000-0000-0000-0000-000000000000\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .updateObjectType(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateObjectTypeRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void listObjectTypeInstances() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"has_more\":false,\"instances\":[{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}],\"limit\":-9007199254740993,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"offset\":-9007199254740993}");
        mock.client
                .ontology()
                .listObjectTypeInstances(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances"),
                mock.requests);
    }

    @Test
    void retrieveObjectTypeInstance() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}");
        mock.client
                .ontology()
                .retrieveObjectTypeInstance(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "primary_key");
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key"),
                mock.requests);
    }

    @Test
    void retrieveObjectTypeInstanceLink() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"has_more\":false,\"instances\":[{\"primary_key\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}},\"properties\":{\"key\":\"value\",\"count\":3,\"ratio\":0.5,\"flags\":[true,false],\"nested\":{\"ok\":true}}}],\"limit\":-9007199254740993,\"object_type_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"offset\":-9007199254740993}");
        mock.client
                .ontology()
                .retrieveObjectTypeInstanceLink(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "primary_key",
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/instances/primary_key/links/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void createObjectTypeProperty() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":false,\"is_title\":true,\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .createObjectTypeProperty(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreatePropertyDefinitionRequest.class,
                                "{\"api_name\":\"sample\",\"data_type\":\"sample\",\"display_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/object-types/3fa85f64-5717-4562-b3fc-2c963f66afa6/properties"),
                mock.requests);
    }

    @Test
    void deleteProperty() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .ontology()
                .deleteProperty(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/ontology/properties/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateProperty() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_name\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"data_type\":\"sample\",\"display_name\":\"sample\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"is_primary_key\":false,\"is_title\":true,\"object_type_id\":\"00000000-0000-0000-0000-000000000000\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .ontology()
                .updateProperty(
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
