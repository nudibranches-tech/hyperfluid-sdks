// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ServiceAccountsTest {

    @Test
    void retrieveSponsor() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"removed_grants\":-2147483648}");
        mock.client
                .serviceAccounts()
                .retrieveSponsor(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor"),
                mock.requests);
    }

    @Test
    void updateSponsor() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"removed_grants\":-2147483648}");
        mock.client
                .serviceAccounts()
                .updateSponsor(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetServiceAccountSponsorRequest.class,
                                "{\"user_id\":\"00000000-0000-0000-0000-000000000000\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/service-accounts/3fa85f64-5717-4562-b3fc-2c963f66afa6/sponsor"),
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
