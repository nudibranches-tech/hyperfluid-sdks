// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ServiceAccountsCrdTest {

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"iam_sa_client_id\":\"sample\",\"iam_sa_credentials_path\":\"sample\",\"iam_sa_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"public_client\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .serviceAccounts()
                .crd()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateServiceAccountCrdRequestBody.class,
                                "{\"client_id\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .crd()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .crd()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateServiceAccountCrdRequestBody.class,
                                "{\"enabled\":true,\"public_client\":false,\"redirect_uris\":[\"sample\"],\"web_origins\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .serviceAccounts()
                .crd()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"),
                mock.requests);
    }

    @Test
    void rotateSecret() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .crd()
                .rotateSecret(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret"),
                mock.requests);
    }
}
