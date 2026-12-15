// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class YggdrasilNodesTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"group\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":123456789,\"steward_required\":false,\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .yggdrasil()
                .nodes()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateNodeRequest.class,
                                "{\"kind\":\"product\",\"name\":\"sample\",\"slug\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes"),
                mock.requests);
    }

    @Test
    void stream() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "text/event-stream",
                        "data: {\"type\":\"steps\",\"steps\":[\"repository\"]}\n\n");
        try (var stream =
                mock.client.yggdrasil().nodes().stream(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateStreamRequest.class,
                                "{\"node\":{\"kind\":\"part\",\"name\":\"sample\",\"slug\":\"sample\"}}"))) {
            stream.forEach(event -> {});
        }
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/stream"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"children\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"needs_owner\":true,\"needs_steward\":false,\"node\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-123456789,\"steward_required\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"path\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"group\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .yggdrasil()
                .nodes()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .yggdrasil()
                .nodes()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"children\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-2147483648,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"needs_owner\":true,\"needs_steward\":false,\"node\":{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"part\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":-123456789,\"steward_required\":true,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"},\"path\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"group\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"spec_version\":2147483647,\"steward_required\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .yggdrasil()
                .nodes()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(cloud.hyperfluid.models.UpdateNodeRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/yggdrasil/nodes/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }
}
