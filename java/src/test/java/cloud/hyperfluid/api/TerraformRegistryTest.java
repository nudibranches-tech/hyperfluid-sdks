// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class TerraformRegistryTest {

    @Test
    void retrieveTerraform() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"providers.v1\":\"sample\"}");
        mock.client.terraformRegistry().retrieveTerraform();
        assertEquals(List.of("GET /.well-known/terraform.json"), mock.requests);
    }

    @Test
    void downloadArtifact() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client.terraformRegistry().downloadArtifact("version", "filename");
        assertEquals(List.of("GET /downloads/terraform-provider/version/filename"), mock.requests);
    }

    @Test
    void listProviderVersions() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"versions\":[{\"platforms\":[{\"arch\":\"sample\",\"os\":\"sample\"}],\"protocols\":[\"sample\"],\"version\":\"sample\"}]}");
        mock.client.terraformRegistry().listProviderVersions("namespace", "provider_type");
        assertEquals(List.of("GET /v1/providers/namespace/provider_type/versions"), mock.requests);
    }

    @Test
    void download() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"arch\":\"sample\",\"download_url\":\"sample\",\"filename\":\"sample\",\"os\":\"sample\",\"protocols\":[\"sample\"],\"shasum\":\"sample\",\"shasums_signature_url\":\"sample\",\"shasums_url\":\"sample\",\"signing_keys\":{\"gpg_public_keys\":[{\"ascii_armor\":\"sample\",\"key_id\":\"sample\"}]}}");
        mock.client
                .terraformRegistry()
                .download("namespace", "provider_type", "version", "os", "arch");
        assertEquals(
                List.of("GET /v1/providers/namespace/provider_type/version/download/os/arch"),
                mock.requests);
    }
}
