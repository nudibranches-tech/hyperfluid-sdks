// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AiAgentsWidgetTests
{
    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_max_question_length\":123456789,\"enabled\":false,\"phase\":\"AgentStopped\",\"warnings\":[\"sample\"]}"
        );
        await mock.Client.AiAgents.Widget.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Enable()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_max_question_length\":123456789,\"enabled\":false,\"phase\":\"AgentStopped\",\"warnings\":[\"sample\"]}"
        );
        await mock.Client.AiAgents.Widget.EnableAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AiAgentWidgetConfig>("{\"privacy_url\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PUT /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Update()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_max_question_length\":123456789,\"enabled\":false,\"phase\":\"AgentStopped\",\"warnings\":[\"sample\"]}"
        );
        await mock.Client.AiAgents.Widget.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AiAgentWidgetConfig>("{\"privacy_url\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Disable()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_max_question_length\":123456789,\"enabled\":false,\"phase\":\"AgentStopped\",\"warnings\":[\"sample\"]}"
        );
        await mock.Client.AiAgents.Widget.DisableAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/disable",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Rotate()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"effective_max_question_length\":123456789,\"enabled\":false,\"phase\":\"AgentStopped\",\"warnings\":[\"sample\"]}"
        );
        await mock.Client.AiAgents.Widget.RotateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/widget/rotate",
            },
            mock.Requests
        );
    }
}
