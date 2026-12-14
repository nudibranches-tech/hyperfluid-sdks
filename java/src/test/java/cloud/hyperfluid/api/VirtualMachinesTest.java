// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VirtualMachinesTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"cpu\":\"sample\",\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingStart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":-123456789,\"name\":\"sample\"}],\"service_state\":\"ApplyFailed\"},\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .virtualMachines()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cpu\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":2147483647,\"name\":\"sample\"}],\"service_state\":\"InvalidName\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .virtualMachines()
                .createCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateVirtualMachineCrdRequestBody.class,
                                "{\"cpu\":\"sample\",\"disk\":\"sample\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/crd"),
                mock.requests);
    }

    @Test
    void retrieveImageCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"sources\":[{\"images\":[{\"description\":\"sample\",\"key\":\"sample\"}],\"name\":\"sample\"}]}");
        mock.client
                .virtualMachines()
                .retrieveImageCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/image-catalog"),
                mock.requests);
    }

    @Test
    void listTags() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        mock.client
                .virtualMachines()
                .listTags(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/tags"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cpu\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":2147483647,\"name\":\"sample\"}],\"service_state\":\"InvalidName\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .virtualMachines()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .virtualMachines()
                .deleteCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void updateCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .virtualMachines()
                .updateCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchVirtualMachineCrdRequestBody.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }

    @Test
    void retrieveMediaCatalog() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"sources\":[{\"images\":[{\"description\":\"sample\",\"key\":\"sample\"}],\"name\":\"sample\"}]}");
        mock.client
                .virtualMachines()
                .retrieveMediaCatalog(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/media-catalog"),
                mock.requests);
    }

    @Test
    void deletePendingChanges() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .virtualMachines()
                .deletePendingChanges(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/pending-changes"),
                mock.requests);
    }

    @Test
    void restart() throws Exception {
        PerseidMock mock =
                new PerseidMock(200, "application/json", "{\"restart_request\":\"sample\"}");
        mock.client
                .virtualMachines()
                .restart(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/restart"),
                mock.requests);
    }

    @Test
    void rootDiskRelease() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"volume_name\":\"sample\"}");
        mock.client
                .virtualMachines()
                .rootDiskRelease(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.ReleaseRootDiskRequestBody.class,
                                "{\"volume_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/root-disk/release"),
                mock.requests);
    }
}
