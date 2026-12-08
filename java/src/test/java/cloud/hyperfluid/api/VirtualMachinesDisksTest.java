// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VirtualMachinesDisksTest {

    @Test
    void attach() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cpu\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":2147483647,\"name\":\"sample\"}],\"service_state\":\"InvalidName\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .virtualMachines()
                .disks()
                .attach(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.AttachVirtualMachineDiskRequestBody.class,
                                "{\"serial\":\"sample\",\"volume_name\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks"),
                mock.requests);
    }

    @Test
    void detach() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"cpu\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"disk\":\"sample\",\"disks\":[{\"guest_path\":\"sample\",\"serial\":\"sample\",\"state\":\"PendingRestart\",\"volume_name\":\"sample\"}],\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"image_key\":\"sample\",\"image_source_ref\":\"sample\",\"memory\":\"sample\",\"name\":\"sample\",\"network\":{\"ports\":[{\"container_port\":2147483647,\"name\":\"sample\"}],\"service_state\":\"InvalidName\"},\"organization_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"running\":true,\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}");
        mock.client
                .virtualMachines()
                .disks()
                .detach(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "volume_name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/disks/volume_name"),
                mock.requests);
    }
}
