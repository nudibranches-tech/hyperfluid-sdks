// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ArgoCdApplicationsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"connection\":{\"host\":\"sample\",\"project\":\"sample\",\"project_warnings\":[{\"kind\":\"destination_outside_environments\",\"namespace\":\"sample\"}],\"ui_base_url\":\"sample\"},\"counters\":{\"failing\":-123456789,\"out_of_sync\":-123456789,\"paused\":-123456789,\"synced\":123456789,\"total\":2147483647},\"items\":[{\"auto_sync\":{\"prune\":false,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"progressing\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"helm\",\"multi_source\":false,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\"}]}");
        mock.client
                .argoCd()
                .applications()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_sync\":{\"prune\":true,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"healthy\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"oci\",\"multi_source\":true,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":true}");
        mock.client
                .argoCd()
                .applications()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .argoCd()
                .applications()
                .delete(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app"),
                mock.requests);
    }

    @Test
    void retrieveDiff() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"changes\":[{\"path_segments\":[\"sample\"]}],\"group\":\"sample\",\"kind\":\"sample\",\"name\":\"sample\",\"namespace\":\"sample\",\"secret\":true,\"truncated\":false}],\"truncated\":true}");
        mock.client
                .argoCd()
                .applications()
                .retrieveDiff(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/diff"),
                mock.requests);
    }

    @Test
    void pause() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_sync\":{\"prune\":true,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"healthy\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"oci\",\"multi_source\":true,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":true}");
        mock.client
                .argoCd()
                .applications()
                .pause(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ArgocdPauseRequest.class,
                                "{\"reason\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/pause"),
                mock.requests);
    }

    @Test
    void refresh() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .argoCd()
                .applications()
                .refresh(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ArgocdRefreshRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/refresh"),
                mock.requests);
    }

    @Test
    void resume() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_sync\":{\"prune\":true,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"healthy\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"oci\",\"multi_source\":true,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":true}");
        mock.client
                .argoCd()
                .applications()
                .resume(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ArgocdResumeRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/resume"),
                mock.requests);
    }

    @Test
    void sync() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"auto_sync\":{\"prune\":true,\"self_heal\":true,\"state\":\"manual\"},\"container_apps\":[{\"name\":\"sample\"}],\"health\":\"healthy\",\"instance\":\"sample\",\"name\":\"sample\",\"origin\":{\"kind\":\"standalone\"},\"source\":{\"kind\":\"oci\",\"multi_source\":true,\"repo_url\":\"sample\",\"target_revision\":\"sample\"},\"sync\":\"out_of_sync\",\"ui_url\":\"sample\",\"can_delete\":true}");
        mock.client
                .argoCd()
                .applications()
                .sync(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "app",
                        PerseidMock.decode(cloud.hyperfluid.models.ArgocdSyncRequest.class, "{}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/argocd/applications/app/sync"),
                mock.requests);
    }
}
