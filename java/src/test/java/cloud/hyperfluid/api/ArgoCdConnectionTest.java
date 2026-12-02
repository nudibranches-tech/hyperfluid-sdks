// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ArgoCdConnectionTest {

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"open_records\":[{\"argo_instance\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"pause\"}],\"project\":\"sample\",\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"token_last4\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"url\":\"sample\"}");
        mock.client
                .argoCd()
                .connection()
                .retrieve(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"open_records\":[{\"argo_instance\":\"sample\",\"at\":\"2024-03-15T10:30:45.123+02:00\",\"by_name\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"pause\"}],\"project\":\"sample\",\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"token_last4\":\"sample\",\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"url\":\"sample\"}");
        mock.client
                .argoCd()
                .connection()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PutArgocdConnectionRequest.class,
                                "{\"project\":\"sample\",\"url\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .argoCd()
                .connection()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection"),
                mock.requests);
    }

    @Test
    void test() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"ok\":false,\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"visible_applications\":-123456789}");
        mock.client
                .argoCd()
                .connection()
                .test(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TestArgocdConnectionRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/connection/test"),
                mock.requests);
    }
}
