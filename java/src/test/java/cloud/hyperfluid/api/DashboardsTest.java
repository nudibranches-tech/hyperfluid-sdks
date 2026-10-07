// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class DashboardsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"draft\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"widget_count\":9007199254740993}]");
        mock.client
                .dashboards()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateDashboardRequest.class,
                                "{\"name\":\"sample\"}"));
        assertEquals(
                List.of("POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards"),
                mock.requests);
    }

    @Test
    void copilot() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"model\":\"sample\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"sql\":\"sample\",\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .copilot(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CopilotGenerateRequest.class,
                                "{\"data_dock_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/copilot"),
                mock.requests);
    }

    @Test
    void listTrash() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"status\":\"draft\",\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"widget_count\":9007199254740993}]");
        mock.client
                .dashboards()
                .listTrash(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/trash"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateDashboardRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .dashboards()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void duplicate() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .duplicate(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.DuplicateDashboardRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/duplicate"),
                mock.requests);
    }

    @Test
    void checkHealth() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"ok\":true,\"title\":\"sample\",\"widget_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}]");
        mock.client
                .dashboards()
                .checkHealth(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/health"),
                mock.requests);
    }

    @Test
    void restore() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .restore(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/restore"),
                mock.requests);
    }

    @Test
    void transfer() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .transfer(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TransferDashboardRequest.class,
                                "{\"new_owner_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/transfer"),
                mock.requests);
    }

    @Test
    void listVersions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"created_by\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"version_no\":123456789,\"widget_count\":-9007199254740993}]");
        mock.client
                .dashboards()
                .listVersions(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions"),
                mock.requests);
    }

    @Test
    void restoreVersion() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"created_by\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"spec_version\":2147483647,\"status\":\"published\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"widgets\":[{\"chart\":{\"chart_type\":\"table\"},\"id\":\"00000000-0000-0000-0000-000000000000\",\"layout\":{\"h\":-123456789,\"w\":123456789,\"x\":-2147483648,\"y\":2147483647},\"title\":\"sample\"}]}");
        mock.client
                .dashboards()
                .restoreVersion(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        1);
        assertEquals(
                List.of(
                        "POST /api/v1/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/dashboards/3fa85f64-5717-4562-b3fc-2c963f66afa6/versions/1/restore"),
                mock.requests);
    }
}
