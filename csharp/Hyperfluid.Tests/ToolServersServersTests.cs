// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ToolServersServersTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"offered\":[{\"available\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"ends_soon\",\"valid_until\":\"sample\"}],\"credential_mode\":\"platform\",\"display_name\":\"sample\",\"entry\":\"sample\",\"limits\":{\"argument_bytes\":-9007199254740993,\"call_duration_seconds\":-2147483648,\"in_flight_per_key\":123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":-123456789,\"result_bytes\":-9007199254740993},\"missing_certifications\":[\"sample\"],\"run_by_platform\":false,\"suggested_name\":\"sample\",\"suspended_by_platform\":false,\"tools\":[{\"effect\":\"write\",\"name\":\"sample\"}]}],\"servers\":[{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"credential_missing\",\"tools_approved\":9007199254740993,\"tools_enabled\":9007199254740993,\"write_tools_enabled\":9007199254740993}],\"write_tools_allowed\":false}"
        );
        await mock.Client.ToolServers.Servers.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task EnableMcp()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.EnableMcpAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.EnableMcpServerBody>("{\"entry\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.RetrieveAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateMcpServerBody>(
                "{\"choices\":{},\"generation\":9007199254740993}"
            )
        );
        Assert.Equal(
            new[] { "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.ToolServers.Servers.DeleteAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        Assert.Equal(
            new[] { "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListCalls()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"calls\":[{\"at\":\"2023-12-31T23:59:59.999-05:30\",\"call_id\":\"00000000-0000-0000-0000-000000000000\",\"caller\":{\"id\":\"00000000-0000-0000-0000-000000000000\",\"kind\":\"service_account\"},\"repeated\":123456789,\"state\":\"unknown\"}],\"complete_through\":\"2024-03-15T10:30:45.123+02:00\",\"freshness\":\"late\",\"since\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.ToolServers.Servers.ListCallsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/calls" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateCredential()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.UpdateCredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name",
            PerseidMock.Decode<global::Hyperfluid.Models.SetMcpCredentialBody>(
                "{\"target_generation\":-9007199254740993,\"token\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteCredential()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.DeleteCredentialAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "name"
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/credential",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Resume()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.ResumeAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/resume" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Suspend()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"all_approved_tools\":false,\"certifications\":[{\"name\":\"sample\",\"state\":\"expired\",\"valid_until\":\"sample\"}],\"credential\":{\"mode\":\"none\",\"state\":\"ready\"},\"effective_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":-123456789,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":123456789,\"in_flight_per_server\":-123456789,\"result_bytes\":9007199254740993},\"generation\":9007199254740993,\"platform_limits\":{\"argument_bytes\":9007199254740993,\"call_duration_seconds\":2147483647,\"in_flight_per_key\":-123456789,\"in_flight_per_organization\":-2147483648,\"in_flight_per_server\":123456789,\"result_bytes\":-9007199254740993},\"summary\":{\"display_name\":\"sample\",\"entry\":\"sample\",\"missing_certifications\":[\"sample\"],\"name\":\"sample\",\"reason\":\"sample\",\"state\":\"invalid\",\"tools_approved\":9007199254740993,\"tools_enabled\":-9007199254740993,\"write_tools_enabled\":-9007199254740993},\"tools\":[{\"approved\":true,\"blocked_by_write_rule\":true,\"enabled\":true,\"name\":\"sample\"}],\"write_tools_allowed\":true}"
        );
        await mock.Client.ToolServers.Servers.SuspendAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"), "name");
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/servers/name/suspend",
            },
            mock.Requests
        );
    }
}
