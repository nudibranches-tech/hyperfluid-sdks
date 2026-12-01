// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VirtualDesktopsTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"items\":[{\"clipboard\":false,\"file_transfer\":false,\"guest_username\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"open_sessions\":2147483647,\"ready\":false,\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}]}");
        mock.client
                .virtualDesktops()
                .list(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-desktops"),
                mock.requests);
    }

    @Test
    void createOrganizationVirtualMachineDesktopSession() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"clipboard\":false,\"destination\":\"sample\",\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"file_transfer\":true,\"gateway_url\":\"sample\",\"password\":\"sample\",\"session_expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"session_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"token\":\"sample\",\"username\":\"sample\"}");
        mock.client
                .virtualDesktops()
                .createOrganizationVirtualMachineDesktopSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-sessions"),
                mock.requests);
    }
}
