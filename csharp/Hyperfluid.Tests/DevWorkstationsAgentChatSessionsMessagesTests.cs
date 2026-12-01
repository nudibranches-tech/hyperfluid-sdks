// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatSessionsMessagesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"completed\":false,\"content\":\"sample\",\"created_at\":\"sample\",\"id\":\"sample\",\"parts\":[{\"kind\":\"text\",\"text\":\"sample\"}],\"role\":\"assistant\",\"session_id\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.Sessions.Messages.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.Sessions.Messages.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            PerseidMock.Decode<global::Hyperfluid.Models.PostMessageRequest>("{\"content\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrievePartContent()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await using var body = await mock.Client.DevWorkstationsAgentChat.Sessions.Messages.RetrievePartContentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            "mid",
            "pid"
        );
        Assert.Equal("sample", System.Text.Encoding.UTF8.GetString(await body.ReadAsBytesAsync()));
        Assert.Equal(
            new[]
            {
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content",
            },
            mock.Requests
        );
    }
}
