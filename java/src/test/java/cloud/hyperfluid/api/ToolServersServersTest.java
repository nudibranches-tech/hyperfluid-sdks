// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class ToolServersServersTest {

    @Test
    void list() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"offered\":[{\"available\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"ends_soon\",\"valid_until\":\"sample\"}],\"credential_mode\":\"platform\",\"display_name\":\"sample\",\"entry\":\"sample\",\"limits\":{\"argument_bytes\":-9007199254740993,\"call_duration_seconds\":-2147483648,\"in_flight_per_key\":123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":-123456789,\"result_bytes\":-9007199254740993},\"missing_certifications\":[\"sample\"],\"run_by_platform\":false,\"suggested_name\":\"sample\",\"suspended_by_platform\":false,\"tools\":[{\"effect\":\"write\",\"name\":\"sample\"}]}],\"servers\":[{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"credential_missing\",\"tools_approved\":9007199254740993,\"tools_enabled\":9007199254740993,\"write_tools_enabled\":9007199254740993}],\"write_tools_allowed\":false}");
        mock.client
                .toolServers()
                .servers()
                .list(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers"),
                mock.requests);
    }

    @Test
    void enableMcp() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .enableMcp(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        PerseidMock.decode(
                                cloud.hyperfluid.models.EnableMcpServerBody.class,
                                "{\"entry\":\"sample\"}"));
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers"),
                mock.requests);
    }

    @Test
    void retrieve() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .retrieve(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"),
                mock.requests);
    }

    @Test
    void update() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .update(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.UpdateMcpServerBody.class,
                                "{\"choices\":{},\"generation\":9007199254740993}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"),
                mock.requests);
    }

    @Test
    void delete() throws Exception {
        PerseidMock mock = new PerseidMock(204, null, "");
        mock.client
                .toolServers()
                .servers()
                .delete(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name"),
                mock.requests);
    }

    @Test
    void listCalls() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"calls\":[{\"at\":\"2023-12-31T23:59:59.999-05:30\",\"call_id\":\"00000000-0000-0000-0000-000000000000\",\"caller\":{\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"service_account\"},\"repeated\":123456789,\"state\":\"unknown\"}],\"complete_through\":\"2024-03-15T10:30:45.123+02:00\",\"freshness\":\"late\",\"since\":\"2023-12-31T23:59:59.999-05:30\"}");
        mock.client
                .toolServers()
                .servers()
                .listCalls(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/calls"),
                mock.requests);
    }

    @Test
    void updateCredential() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .updateCredential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
                        "name",
                        PerseidMock.decode(
                                cloud.hyperfluid.models.SetMcpCredentialBody.class,
                                "{\"target_generation\":-9007199254740993,\"token\":\"sample\"}"));
        assertEquals(
                List.of(
                        "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential"),
                mock.requests);
    }

    @Test
    void deleteCredential() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .deleteCredential(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "DELETE"
                            + " /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential"),
                mock.requests);
    }

    @Test
    void resume() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .resume(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/resume"),
                mock.requests);
    }

    @Test
    void suspend() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}");
        mock.client
                .toolServers()
                .servers()
                .suspend(java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        assertEquals(
                List.of(
                        "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/suspend"),
                mock.requests);
    }
}
