// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class KafkaSchemasSchemasSubjectsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"subjects\":[{\"compatibility\":\"FULL\",\"latest_version\":-2147483648,\"schema_type\":\"json\",\"subject\":\"sample\"}]}");
        mock.client
                .kafkaSchemas()
                .schemas()
                .subjects()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects"),
                mock.requests);
    }

    @Test
    void updateCompatibility() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"level\":\"FORWARD\",\"subject\":\"sample\"}");
        mock.client
                .kafkaSchemas()
                .schemas()
                .subjects()
                .updateCompatibility(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "subject",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetKafkaSchemaCompatibilityRequest.class,
                                "{\"level\":\"FORWARD\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility"),
                mock.requests);
    }

    @Test
    void checkKafkaCompatibility() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"is_compatible\":false,\"messages\":[\"sample\"]}");
        mock.client
                .kafkaSchemas()
                .schemas()
                .subjects()
                .checkKafkaCompatibility(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "subject",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CheckKafkaSchemaCompatibilityRequest.class,
                                "{\"schema\":\"sample\",\"schema_type\":\"protobuf\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/compatibility-check"),
                mock.requests);
    }

    @Test
    void listVersions() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"versions\":[-2147483648]}");
        mock.client
                .kafkaSchemas()
                .schemas()
                .subjects()
                .listVersions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "subject");
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions"),
                mock.requests);
    }

    @Test
    void createVersion() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"id\":-2147483648}");
        mock.client
                .kafkaSchemas()
                .schemas()
                .subjects()
                .createVersion(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "subject",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.RegisterKafkaSchemaRequest.class,
                                "{\"schema\":\"sample\",\"schema_type\":\"protobuf\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions"),
                mock.requests);
    }

    @Test
    void retrieveVersion() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"id\":-2147483648,\"references\":[{\"name\":\"sample\",\"subject\":\"sample\",\"version\":-123456789}],\"schema\":\"sample\",\"schema_type\":\"protobuf\",\"subject\":\"sample\",\"version\":2147483647}");
        mock.client
                .kafkaSchemas()
                .schemas()
                .subjects()
                .retrieveVersion(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "subject",
                        "version");
        assertEquals(
                List.of(
                        "GET /api/v1/kafka-services/3fa85f64-5717-4562-b3fc-2c963f66afa6/schemas/subjects/subject/versions/version"),
                mock.requests);
    }
}
