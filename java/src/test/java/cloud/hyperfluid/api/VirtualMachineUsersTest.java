// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class VirtualMachineUsersTest {

    @Test
    void listOrganizationVirtualMachineUsers() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"data\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"has_password\":true,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2023-12-31T23:59:59.999-05:30\",\"username\":\"sample\",\"virtual_machine_id\":\"00000000-0000-0000-0000-000000000000\"}],\"limit\":9007199254740993,\"page\":-9007199254740993,\"total\":9007199254740993}");
        mock.client
                .virtualMachineUsers()
                .listOrganizationVirtualMachineUsers(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users"),
                mock.requests);
    }

    @Test
    void createCrd() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"has_password\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"username\":\"sample\",\"virtual_machine_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}");
        mock.client
                .virtualMachineUsers()
                .createCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.CreateVirtualMachineUserCrdRequestBody
                                        .class,
                                "{\"username\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/crd"),
                mock.requests);
    }

    @Test
    void listOrganizationVirtualMachineUsersTags() throws Exception {
        PerseidMock mock = new PerseidMock(200, "application/json", "{\"tags\":[\"sample\"]}");
        mock.client
                .virtualMachineUsers()
                .listOrganizationVirtualMachineUsersTags(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/tags"),
                mock.requests);
    }

    @Test
    void retrieveOrganizationVirtualMachineUser() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"has_password\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"username\":\"sample\",\"virtual_machine_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}");
        mock.client
                .virtualMachineUsers()
                .retrieveOrganizationVirtualMachineUser(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void updateOrganizationVirtualMachineUser() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"created_at\":\"2024-03-15T10:30:45.123+02:00\",\"has_password\":false,\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\",\"tags\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\",\"username\":\"sample\",\"virtual_machine_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}");
        mock.client
                .virtualMachineUsers()
                .updateOrganizationVirtualMachineUser(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.PatchVirtualMachineUserRequestBody.class,
                                "{}"));
        assertEquals(
                List.of(
                        "PATCH"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                mock.requests);
    }

    @Test
    void deleteOrganizationVirtualMachineUserCrd() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .virtualMachineUsers()
                .deleteOrganizationVirtualMachineUserCrd(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/virtual-machines/3fa85f64-5717-4562-b3fc-2c963f66afa6/users/3fa85f64-5717-4562-b3fc-2c963f66afa6/crd"),
                mock.requests);
    }
}
