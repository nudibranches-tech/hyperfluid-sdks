// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatPermissionPolicyTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsAgentChat.PermissionPolicy.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsAgentChat.PermissionPolicy.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdatePermissionPolicyRequest>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ResetSession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.PermissionPolicy.ResetSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy/reset-session",
            },
            mock.Requests
        );
    }
}
