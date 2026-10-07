// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatTests
{
    [Fact]
    public async Task ListDevWorkstationAgentCatalog()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"default_system_prompt\":\"sample\",\"description\":\"sample\",\"id\":\"sample\",\"layout\":\"sample\",\"name\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentCatalogAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/catalog" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentFiles()
    {
        using var mock = new PerseidMock(200, "application/json", "[{\"name\":\"sample\",\"path\":\"sample\"}]");
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentFilesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/files" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentModels()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"sample\",\"label\":\"sample\",\"provider\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentModelsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/models" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentModes()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"description\":\"sample\",\"mode\":\"sample\",\"name\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentModesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/modes" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDevWorkstationAgentPermissionPolicy()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsAgentChat.RetrieveDevWorkstationAgentPermissionPolicyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy" },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdateDevWorkstationAgentPermissionPolicy()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"allow_all\":false,\"preset\":\"default\",\"tools\":[{\"action\":\"deny\",\"tool\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsAgentChat.UpdateDevWorkstationAgentPermissionPolicyAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdatePermissionPolicyRequest>("{}")
        );
        Assert.Equal(
            new[] { "PUT /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permission-policy" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AgentPermissionPolicyResetSessionDevWorkstation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.AgentPermissionPolicyResetSessionDevWorkstationAsync(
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

    [Fact]
    public async Task ListDevWorkstationAgentPermissions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"action\":\"sample\",\"id\":\"sample\",\"resources\":[\"sample\"],\"session_id\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentPermissionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/permissions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentQuestions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"id\":\"sample\",\"questions\":[{\"custom\":false,\"header\":\"sample\",\"multiple\":true,\"options\":[{\"description\":\"sample\",\"label\":\"sample\"}],\"question\":\"sample\"}],\"session_id\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentQuestionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RejectDevWorkstationAgentQuestion()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.RejectDevWorkstationAgentQuestionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid"
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reject" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ReplyDevWorkstationAgentQuestion()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.ReplyDevWorkstationAgentQuestionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "rid",
            PerseidMock.Decode<global::Hyperfluid.Models.QuestionReplyRequest>("{\"answers\":[[\"sample\"]]}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/questions/rid/reply" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentSessions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"created_at\":\"sample\",\"id\":\"sample\",\"title\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentSessionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDevWorkstationAgentSession()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"catalog_id\":\"sample\",\"id\":\"sample\"}");
        await mock.Client.DevWorkstationsAgentChat.CreateDevWorkstationAgentSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateSessionRequest>("{\"catalog_id\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task DeleteDevWorkstationAgentSession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.DeleteDevWorkstationAgentSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "DELETE /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AbortDevWorkstationAgentSession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.AbortDevWorkstationAgentSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/abort" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CompactDevWorkstationAgentSession()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.CompactDevWorkstationAgentSessionAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/compact" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentSessionMessages()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"completed\":false,\"content\":\"sample\",\"created_at\":\"sample\",\"id\":\"sample\",\"parts\":[{\"kind\":\"text\",\"text\":\"sample\"}],\"role\":\"user\",\"session_id\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentSessionMessagesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid"
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CreateDevWorkstationAgentSessionMessage()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.CreateDevWorkstationAgentSessionMessageAsync(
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
    public async Task RetrieveDevWorkstationAgentSessionMessagePartContent()
    {
        using var mock = new PerseidMock(200, "application/octet-stream", "sample");
        await mock.Client.DevWorkstationsAgentChat.RetrieveDevWorkstationAgentSessionMessagePartContentAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "sid",
            "mid",
            "pid"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/sessions/sid/messages/mid/parts/pid/content",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ReplyDevWorkstationAgentSessionPermission()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsAgentChat.ReplyDevWorkstationAgentSessionPermissionAsync(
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

    [Fact]
    public async Task ListDevWorkstationAgentWorkspaces()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branches\":[\"sample\"],\"current_branch\":\"sample\",\"worktrees\":[{\"branch\":\"sample\",\"is_main\":false,\"path\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsAgentChat.ListDevWorkstationAgentWorkspacesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AgentWorkspacesPrepareDevWorkstation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branch\":\"sample\",\"directory\":\"sample\",\"repo\":\"sample\",\"worktree\":true}"
        );
        await mock.Client.DevWorkstationsAgentChat.AgentWorkspacesPrepareDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.SessionWorkspaceRequest>(
                "{\"mode\":\"branch\",\"repo\":\"sample\"}"
            )
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces/prepare" },
            mock.Requests
        );
    }
}
