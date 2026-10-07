// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class AiAgentsTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}]"
        );
        await mock.Client.AiAgents.ListAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AiAgents.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateAiAgentRequest>(
                "{\"harbor_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"}}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListCapabilities()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"capabilities\":[{\"capability\":\"sample\",\"default_enabled\":false,\"description\":\"sample\",\"name\":\"sample\",\"needs_data_source\":false,\"preamble\":\"sample\",\"tools\":[\"sample\"]}]}"
        );
        await mock.Client.AiAgents.ListCapabilitiesAsync(Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/capabilities" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AiAgents.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AiAgents.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"budgets\":{},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"data_sources\":[{\"data_dock_id\":\"00000000-0000-0000-0000-000000000000\",\"slug\":\"sample\"}],\"desired_state\":\"Running\",\"harbor_id\":\"00000000-0000-0000-0000-000000000000\",\"id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\",\"inference\":{\"provider\":\"sample\"},\"interfaces\":[\"sample\"],\"name\":\"sample\",\"organization_id\":\"00000000-0000-0000-0000-000000000000\",\"owner_user_id\":\"sample\",\"question_set\":[\"sample\"],\"slug\":\"sample\",\"status\":{\"phase\":\"sample\"},\"system_prompt\":\"sample\",\"tools\":[\"sample\"],\"updated_at\":\"2024-03-15T10:30:45.123+02:00\"}"
        );
        await mock.Client.AiAgents.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateAiAgentRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Ask()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"answer\":\"sample\",\"session_id\":\"3fa85f64-5717-4562-b3fc-2c963f66afa6\"}"
        );
        await mock.Client.AiAgents.AskAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.AskAiAgentRequest>("{\"question\":\"sample\"}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/ask",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListMailStats()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"enabled\":false,\"errors\":9007199254740993,\"ignored_senders\":-9007199254740993,\"received\":-9007199254740993,\"replied\":9007199254740993}"
        );
        await mock.Client.AiAgents.ListMailStatsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/mail-stats",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveMemory()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.AiAgents.RetrieveMemoryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/memory",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListSessions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"sessions\":[{\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"interface\":\"sample\",\"last_activity_at\":\"2024-03-15T10:30:45.123+02:00\",\"turns\":9007199254740993}]}"
        );
        await mock.Client.AiAgents.ListSessionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveSession()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"turns\":[{\"content\":\"sample\",\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"role\":\"sample\"}]}"
        );
        await mock.Client.AiAgents.RetrieveSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteSession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.AiAgents.DeleteSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/ai-agents/3fa85f64-5717-4562-b3fc-2c963f66afa6/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }
}
