// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class ToolServersTests
{
    [Fact]
    public async Task RetrieveOrganizationMcpGatewayUsage()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"bucket_seconds\":-9007199254740993,\"callers\":[{\"caller\":{\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"kind\":\"service_account\"},\"counts\":{\"calls\":9007199254740993,\"failed\":9007199254740993,\"refused\":-9007199254740993,\"succeeded\":-9007199254740993,\"unknown\":9007199254740993}}],\"coverage\":{\"counted_from\":\"2024-03-15T10:30:45.123+02:00\",\"counted_through\":\"2023-12-31T23:59:59.999-05:30\",\"freshness\":\"current\"},\"from\":\"2024-03-15T10:30:45.123+02:00\",\"more_callers\":false,\"more_tools\":true,\"series\":[{\"counts\":{\"calls\":9007199254740993,\"failed\":9007199254740993,\"refused\":-9007199254740993,\"succeeded\":9007199254740993,\"unknown\":-9007199254740993},\"start\":\"2024-03-15T10:30:45.123+02:00\"}],\"servers\":[{\"counts\":{\"calls\":9007199254740993,\"failed\":9007199254740993,\"refused\":9007199254740993,\"succeeded\":9007199254740993,\"unknown\":9007199254740993}}],\"to\":\"2023-12-31T23:59:59.999-05:30\",\"tools\":[{\"counts\":{\"calls\":9007199254740993,\"failed\":9007199254740993,\"refused\":-9007199254740993,\"succeeded\":9007199254740993,\"unknown\":-9007199254740993}}],\"totals\":{\"calls\":9007199254740993,\"failed\":9007199254740993,\"refused\":-9007199254740993,\"succeeded\":9007199254740993,\"unknown\":9007199254740993}}"
        );
        await mock.Client.ToolServers.RetrieveOrganizationMcpGatewayUsageAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/mcp-gateway/usage" },
            mock.Requests
        );
    }
}
