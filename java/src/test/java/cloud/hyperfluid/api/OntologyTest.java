// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class OntologyTest {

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
}
