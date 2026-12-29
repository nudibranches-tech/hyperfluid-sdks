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
                        "{\"items\":[{\"clipboard\":false,\"file_transfer\":true,\"guest_username\":\"sample\",\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"name\":\"sample\",\"open_sessions\":-2147483648,\"ready\":false,\"transport\":{\"bluewarp_ready\":false,\"restart_required\":true},\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}]}");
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
                        "{\"channels\":{\"audio\":{\"in\":\"not_on_this_desktop\",\"out\":\"off_by_organization\"},\"clipboard\":{\"from_desktop\":\"allowed\",\"to_desktop\":\"not_on_this_desktop\"},\"display\":{\"resize\":\"next_session\"},\"drive\":{\"read\":\"off_while_recording\",\"write\":\"off_while_recording\"},\"file\":{\"from_desktop\":\"off_while_recording\",\"to_desktop\":\"next_session\"}},\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"grants\":[\"audio_in\"],\"host_certificate_hashes\":[\"sample\"],\"host_identity_sha256\":\"sample\",\"lease_seconds\":9007199254740993,\"output\":{\"fps\":2147483647,\"height\":2147483647,\"width\":123456789},\"relay_url\":\"sample\",\"session_expires_at\":\"2023-12-31T23:59:59.999-05:30\",\"session_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ticket\":\"sample\",\"token\":\"sample\"}");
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
                        "{\"channels\":{\"audio\":{\"in\":\"not_on_this_desktop\",\"out\":\"off_by_organization\"},\"clipboard\":{\"from_desktop\":\"allowed\",\"to_desktop\":\"not_on_this_desktop\"},\"display\":{\"resize\":\"next_session\"},\"drive\":{\"read\":\"off_while_recording\",\"write\":\"off_while_recording\"},\"file\":{\"from_desktop\":\"off_while_recording\",\"to_desktop\":\"next_session\"}},\"expires_at\":\"2024-03-15T10:30:45.123+02:00\",\"grants\":[\"audio_in\"],\"token\":\"sample\"}");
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
    void updateOrganizationVirtualMachineDesktopChannels() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"clipboard\":false,\"file_transfer\":false,\"guest_username\":\"sample\",\"owner_is_member\":false,\"owner_user_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"ready\":false}");
        mock.client
                .virtualDesktops()
                .updateOrganizationVirtualMachineDesktopChannels(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.OptOutOfDesktopChannelsBody.class, "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/desktop/channels"),
                mock.requests);
    }
}
