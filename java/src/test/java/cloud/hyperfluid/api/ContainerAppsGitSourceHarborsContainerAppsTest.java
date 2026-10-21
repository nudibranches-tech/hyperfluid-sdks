// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ContainerAppsGitSourceHarborsContainerAppsTest {

    @Test
    void imageSourceForgejoCredential() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"credential\":\"sample\",\"replaced\":true,\"username\":\"sample\"}");
        mock.client
                .containerAppsGitSource()
                .harbors()
                .containerApps()
                .imageSourceForgejoCredential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.LinkForgejoCredentialRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/forgejo-credential"),
                mock.requests);
    }

    @Test
    void previewImageSource() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200, "application/json", "{\"containers\":[\"sample\"],\"ok\":true}");
        mock.client
                .containerAppsGitSource()
                .harbors()
                .containerApps()
                .previewImageSource(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PreviewImageSourceRequest.class,
                                "{\"source\":{\"credential\":{\"name\":\"sample\",\"type\":\"controlplane\"},\"provider\":\"github\",\"repository\":\"sample\"}}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/preview"),
                mock.requests);
    }

    @Test
    void testGitCredential() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"ok\":true,\"truncated\":true}");
        mock.client
                .containerAppsGitSource()
                .harbors()
                .containerApps()
                .testGitCredential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.TestGitCredentialRequest.class,
                                "{\"credential\":\"sample\",\"provider\":\"gitlab\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/container-apps/image-source/test-credential"),
                mock.requests);
    }
}
