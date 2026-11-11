// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class IdentityProvidersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"providers\":[{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}],\"sign_in_enforced_by_platform\":true}");
        mock.client
                .identityProviders()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}");
        mock.client
                .identityProviders()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateIdentityProviderRequest.class,
                                "{\"alias\":\"sample\",\"display_name\":\"sample\",\"kind\":\"oidc\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers"),
                mock.requests);
    }

    @Test
    void samlMetadata() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"signing_certificates\":[\"sample\"]}");
        mock.client
                .identityProviders()
                .samlMetadata(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ImportSamlMetadataRequest.class,
                                "{\"metadata_xml\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/saml-metadata"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}");
        mock.client
                .identityProviders()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "alias");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"alias\":\"sample\",\"display_name\":\"sample\",\"enabled\":true,\"kind\":\"saml\",\"managed_by_platform\":true,\"suspended_by_platform\":false}");
        mock.client
                .identityProviders()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "alias",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateIdentityProviderRequest.class,
                                "{\"display_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .identityProviders()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "alias");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/identity-providers/alias"),
                mock.requests);
    }
}
