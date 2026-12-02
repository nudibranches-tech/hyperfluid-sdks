// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ArgoCdApplicationsRevisionsTest {

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_sync\":{\"prune\":true,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"healthy\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"oci\",\"multi_source\":true,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":true}");
        mock.client
                .argoCd()
                .applications()
                .revisions()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ArgocdChangeRevisionRequest.class,
                                "{\"revision\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revision"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"branches\":[\"sample\"],\"current\":\"sample\",\"kind\":\"helm\",\"listable\":true,\"tags\":[\"sample\"],\"versions\":[\"sample\"]}");
        mock.client
                .argoCd()
                .applications()
                .revisions()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/revisions"),
                mock.requests);
    }
}
