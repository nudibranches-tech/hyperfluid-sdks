// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatSessionsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"sample\",\"id\":\"sample\",\"title\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.Sessions.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"catalog_id\":\"sample\",\"id\":\"sample\"}");
        await mock.Client.DevWorkstationsAgentChat.Sessions.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSessionRequest>("{\"catalog_id\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.Sessions.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Abort()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.Sessions.AbortAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Compact()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.Sessions.CompactAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ReplyPermission()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.Sessions.ReplyPermissionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            "rid",
            PerseidMock.Decode<global::Hyperfluid.Models.PermissionReplyRequest>("{\"reply\":\"once\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/permissions/rid/reply",
            },
            mock.Requests
        );
    }
}
