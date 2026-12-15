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
                        "{\"items\":[{\"clipboard\":false,\"file_transfer\":false,\"guest_username\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"open_sessions\":2147483647,\"ready\":false,\"transport\":{\"bluewarp_allowed\":true,\"bluewarp_available\":true,\"bluewarp_ready\":true,\"default\":\"bluewarp\",\"rdp_allowed\":true},\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}]}");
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
    void createOrganizationVirtualMachineBluewarpSession() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"grants\":[\"view\"],\"host_certificate_hashes\":[\"sample\"],\"host_identity_sha256\":\"sample\",\"lease_seconds\":-9007199254740993,\"output\":{\"fps\":-123456789,\"height\":123456789,\"width\":2147483647},\"relay_url\":\"sample\",\"session_expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"session_id\":\"00000000-0000-0000-0000-000000000000\",\"ticket\":\"sample\",\"token\":\"sample\"}");
        mock.client
                .virtualDesktops()
                .createOrganizationVirtualMachineBluewarpSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.OpenVirtualDesktopBluewarpSessionBody.class,
                                "{\"client\":\"native\",\"key_algorithm\":\"Ed25519\",\"key_thumbprint\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions"),
                mock.requests);
    }

    @Test
    void renewOrganizationVirtualMachineBluewarpSession() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"grants\":[\"view\"],\"token\":\"sample\"}");
        mock.client
                .virtualDesktops()
                .renewOrganizationVirtualMachineBluewarpSession(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/bluewarp-sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/renew"),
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

    @Test
    void updateOrganizationVirtualMachineDesktopTransport() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .virtualDesktops()
                .updateOrganizationVirtualMachineDesktopTransport(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetVirtualDesktopTransportBody.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop-transport"),
                mock.requests);
    }
}
