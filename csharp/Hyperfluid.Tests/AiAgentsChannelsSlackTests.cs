// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AiAgentsChannelsSlackTests
{
    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}"
        );
        await mock.Client.AiAgents.Channels.Slack.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AiAgentSlackChannelConfig>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_platform_tools\":false,\"discord\":{\"state\":{\"configured\":false,\"settled\":false}},\"matrix\":{\"relogin_pending\":false,\"relogin_required\":true,\"state\":{\"configured\":false,\"settled\":false}},\"slack\":{\"state\":{\"configured\":false,\"settled\":true}}}"
        );
        await mock.Client.AiAgents.Channels.Slack.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveManifest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"app_token_scope\":\"sample\",\"manifest\":\"sample\",\"notes\":[\"sample\"]}"
        );
        await mock.Client.AiAgents.Channels.Slack.RetrieveManifestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/channels/slack/manifest",
            },
            mock.Requests
        );
    }
}
