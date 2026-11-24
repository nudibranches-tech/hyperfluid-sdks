// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VolumeBackupsTest {

    @Test
    void listOrganizationHarborVolumeBackupCoverage() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"claim_name\":\"sample\",\"consecutive_failures\":-2147483648,\"in_flight\":false,\"point_count\":-2147483648,\"source_kind\":\"ContainerApp\",\"source_name\":\"sample\",\"workspace\":false}]");
        mock.client
                .volumeBackups()
                .listOrganizationHarborVolumeBackupCoverage(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backup-coverage"),
                mock.requests);
    }

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"claim_name\":\"sample\",\"in_flight\":false,\"name\":\"sample\",\"origin\":\"Final\",\"source_kind\":\"DevWorkstation\",\"source_name\":\"sample\",\"workspace\":false}]");
        mock.client
                .volumeBackups()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups"),
                mock.requests);
    }

    @Test
    void create() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"claim_name\":\"sample\",\"in_flight\":false,\"name\":\"sample\",\"origin\":\"Final\",\"source_kind\":\"DevWorkstation\",\"source_name\":\"sample\",\"workspace\":false}");
        mock.client
                .volumeBackups()
                .create(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateVolumeBackupRequest.class,
                                "{\"claim_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"claim_name\":\"sample\",\"in_flight\":false,\"name\":\"sample\",\"origin\":\"Final\",\"source_kind\":\"DevWorkstation\",\"source_name\":\"sample\",\"workspace\":false}");
        mock.client
                .volumeBackups()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-backups/name"),
                mock.requests);
    }

    @Test
    void listOrganizationHarborVolumeRestores() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "[{\"backup_name\":\"sample\",\"claim_name\":\"sample\",\"consumer_kind\":\"ContainerApp\",\"consumer_name\":\"sample\",\"hold_retained\":true,\"in_flight\":false,\"mode\":\"InPlace\",\"name\":\"sample\",\"workspace\":true}]");
        mock.client
                .volumeBackups()
                .listOrganizationHarborVolumeRestores(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores"),
                mock.requests);
    }

    @Test
    void createOrganizationHarborVolumeRestore() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"backup_name\":\"sample\",\"claim_name\":\"sample\",\"consumer_kind\":\"ContainerApp\",\"consumer_name\":\"sample\",\"hold_retained\":true,\"in_flight\":false,\"mode\":\"InPlace\",\"name\":\"sample\",\"workspace\":true}");
        mock.client
                .volumeBackups()
                .createOrganizationHarborVolumeRestore(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateVolumeRestoreRequest.class,
                                "{\"backup_name\":\"sample\",\"consumer_kind\":\"DevWorkstation\",\"consumer_name\":\"sample\",\"mode\":\"NewClaim\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationHarborVolumeRestore() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"backup_name\":\"sample\",\"claim_name\":\"sample\",\"consumer_kind\":\"ContainerApp\",\"consumer_name\":\"sample\",\"hold_retained\":true,\"in_flight\":false,\"mode\":\"InPlace\",\"name\":\"sample\",\"workspace\":true}");
        mock.client
                .volumeBackups()
                .retrieveOrganizationHarborVolumeRestore(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name"),
                mock.requests);
    }

    @Test
    void deleteOrganizationHarborVolumeRestore() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .volumeBackups()
                .deleteOrganizationHarborVolumeRestore(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/volume-restores/name"),
                mock.requests);
    }
}
