// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class AirflowConnectionsTest {

    @Test
    void listOrganizationAirflowConnections() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"airflow_name\":\"sample\",\"collision\":true,\"conditions\":[{\"status\":\"sample\",\"type_\":\"sample\"}],\"conn_id\":\"sample\",\"connection_type\":\"sample\",\"connectivity_testable\":false,\"name\":\"sample\",\"permission_level_applies\":true,\"phase\":\"sample\",\"resolved_permission_level\":\"sample\",\"spec_observed\":false}]");
        mock.client
                .airflowConnections()
                .listOrganizationAirflowConnections(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections"),
                mock.requests);
    }

    @Test
    void createOrganizationAirflowConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"airflow_name\":\"sample\",\"collision\":true,\"conditions\":[{\"status\":\"sample\",\"type_\":\"sample\"}],\"conn_id\":\"sample\",\"connection_type\":\"sample\",\"connectivity_testable\":false,\"name\":\"sample\",\"permission_level_applies\":true,\"phase\":\"sample\",\"resolved_permission_level\":\"sample\",\"spec_observed\":false}");
        mock.client
                .airflowConnections()
                .createOrganizationAirflowConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateAirflowConnectionRequest.class,
                                "{\"conn_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationAirflowConnection() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"airflow_name\":\"sample\",\"collision\":true,\"conditions\":[{\"status\":\"sample\",\"type_\":\"sample\"}],\"conn_id\":\"sample\",\"connection_type\":\"sample\",\"connectivity_testable\":false,\"name\":\"sample\",\"permission_level_applies\":true,\"phase\":\"sample\",\"resolved_permission_level\":\"sample\",\"spec_observed\":false}");
        mock.client
                .airflowConnections()
                .retrieveOrganizationAirflowConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "connection_name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"),
                mock.requests);
    }

    @Test
    void deleteOrganizationAirflowConnection() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .airflowConnections()
                .deleteOrganizationAirflowConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "connection_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"),
                mock.requests);
    }

    @Test
    void updateOrganizationAirflowConnection() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .airflowConnections()
                .updateOrganizationAirflowConnection(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "connection_name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchAirflowConnectionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name"),
                mock.requests);
    }

    @Test
    void createS3Session() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"access_key_id\":\"sample\",\"endpoint\":\"sample\",\"region\":\"sample\",\"secret_access_key\":\"sample\",\"session_token\":\"sample\"}");
        mock.client
                .airflowConnections()
                .createS3Session(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "connection_name");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/airflows/3fa85f64-5717-4562-b3fc-2c963f66afa6/connections/connection_name/s3-session"),
                mock.requests);
    }
}
