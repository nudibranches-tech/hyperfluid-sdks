// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ServiceAccountsTest {

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":false,\"iam_sa_client_id\":\"sample\",\"iam_sa_credentials_path\":\"sample\",\"iam_sa_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"public_client\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .serviceAccounts()
                .createCrd(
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
    void retrieveCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .retrieveCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"),
                mock.requests);
    }

    @Test
    void updateCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .updateCrd(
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
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .serviceAccounts()
                .deleteCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id"),
                mock.requests);
    }

    @Test
    void rotateSecretCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"client_id\":\"sample\",\"direct_access_grants_enabled\":false,\"enabled\":true,\"public_client\":false,\"ready\":true,\"redirect_uris\":[\"sample\"],\"secret_rotation_pending\":true,\"service_accounts_enabled\":false,\"web_origins\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .rotateSecretCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "client_id");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/crd/client_id/rotate-secret"),
                mock.requests);
    }

    @Test
    void listAttributes() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"attributes\":[\"sample\"]}");
        mock.client
                .serviceAccounts()
                .listAttributes(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"),
                mock.requests);
    }

    @Test
    void updateAttributes() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .serviceAccounts()
                .updateAttributes(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetServiceAccountAttributesRequest.class,
                                "{\"attributes\":[\"sample\"]}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"),
                mock.requests);
    }

    @Test
    void createAttribute() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .serviceAccounts()
                .createAttribute(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AddServiceAccountAttributeRequest.class,
                                "{\"attribute\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes"),
                mock.requests);
    }

    @Test
    void deleteAttribute() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .serviceAccounts()
                .deleteAttribute(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "attribute");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/attributes/attribute"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"service_accounts\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"enabled\":true,\"iam_sa_client_id\":\"sample\",\"iam_sa_credentials_path\":\"sample\",\"iam_sa_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"public_client\":false,\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}]}");
        mock.client
                .serviceAccounts()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts"),
                mock.requests);
    }

    @Test
    void download() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"api_url\":\"sample\",\"auth_uri\":\"sample\",\"client_id\":\"sample\",\"client_secret\":\"sample\",\"issuer\":\"sample\",\"org\":\"sample\",\"org_id\":\"00000000-0000-0000-0000-000000000000\",\"token_uri\":\"sample\"}");
        mock.client
                .serviceAccounts()
                .download(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/orgs/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/download"),
                mock.requests);
    }
}
