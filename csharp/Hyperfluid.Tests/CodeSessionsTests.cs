// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class CodeSessionsTests
{
    [Fact]
    public async Task CodeListOrganizationSessions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\"}]"
        );
        await mock.Client.Code.Sessions.CodeListOrganizationSessionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions" },
            mock.Requests
        );
    }

    [Fact]
    public async Task CodeListSessions()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\"}]"
        );
        await mock.Client.Code.Sessions.CodeListSessionsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Create()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}"
        );
        await mock.Client.Code.Sessions.CreateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CreateCodeSessionRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retrieve()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}"
        );
        await mock.Client.Code.Sessions.RetrieveAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Delete()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Code.Sessions.DeleteAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "DELETE /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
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
            "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}"
        );
        await mock.Client.Code.Sessions.UpdateAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.UpdateCodeSessionRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "PATCH /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Abort()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.Code.Sessions.AbortAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/abort",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListAgents()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"description\":\"sample\",\"mode\":\"sample\",\"name\":\"sample\"}]"
        );
        await mock.Client.Code.Sessions.ListAgentsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/agents",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListChanges()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"diff\":\"sample\",\"files\":[{\"additions\":-9007199254740993,\"deletions\":-9007199254740993,\"path\":\"sample\",\"status\":\"sample\"}]}"
        );
        await mock.Client.Code.Sessions.ListChangesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/changes",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListCommands()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"kind\":\"command\",\"name\":\"sample\",\"source\":\"sample\"}]"
        );
        await mock.Client.Code.Sessions.ListCommandsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/commands",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Compact()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.Code.Sessions.CompactAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/compact",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveContext()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cache_read\":-9007199254740993,\"cache_write\":9007199254740993,\"input\":9007199254740993,\"output\":-9007199254740993,\"reasoning\":9007199254740993,\"used_tokens\":-9007199254740993}"
        );
        await mock.Client.Code.Sessions.RetrieveContextAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/context",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Fork()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}"
        );
        await mock.Client.Code.Sessions.ForkAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.ForkCodeSessionRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/fork",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveNetwork()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"always_allowed\":[\"platform_api\"],\"blocked\":[{\"count\":-9007199254740993,\"destination\":\"sample\",\"last_seen\":\"2023-12-31T23:59:59.999-05:30\"}],\"blocked_available\":false,\"lists\":[\"sample\"],\"window_secs\":9007199254740993}"
        );
        await mock.Client.Code.Sessions.RetrieveNetworkAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/network",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListPorts()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"ports\":[{\"declared\":false,\"detected\":false,\"port\":2147483647}],\"skipped\":[{\"port\":-123456789,\"reason\":\"sample\"}]}"
        );
        await mock.Client.Code.Sessions.ListPortsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/ports",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task UpdatePreviewAuthorize()
    {
        using var mock = new PerseidMock(200, "application/json", "{}");
        await mock.Client.Code.Sessions.UpdatePreviewAuthorizeAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            1
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/preview-authorize/1",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task PullRequest()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branch\":\"sample\",\"repository\":\"sample\",\"url\":\"sample\"}"
        );
        await mock.Client.Code.Sessions.PullRequestAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CodePullRequestRequest>("{}")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/pull-request",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListResources()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"measured_at\":\"2023-12-31T23:59:59.999-05:30\"}"
        );
        await mock.Client.Code.Sessions.ListResourcesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/resources",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task Retry()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"access\":{\"can_delete\":false,\"can_fork\":false,\"can_manage\":true,\"can_prompt\":true,\"can_read_transcript\":false},\"created_at\":\"2023-12-31T23:59:59.999-05:30\",\"id\":\"00000000-0000-0000-0000-000000000000\",\"is_owner\":true,\"last_activity_at\":\"2023-12-31T23:59:59.999-05:30\",\"name\":\"sample\",\"owner\":{\"kind\":\"user\",\"name\":\"sample\"},\"permission_mode\":\"auto\",\"phase\":\"suspended\",\"purpose\":\"automated\",\"repositories\":[{\"cloned\":true,\"name\":\"sample\",\"provider\":\"gitlab\",\"url\":\"sample\"}],\"suspended\":false,\"title\":\"sample\",\"title_source\":\"agent\",\"visibility\":\"team_view\",\"failed_prompts\":9007199254740993,\"queued_prompts\":-9007199254740993,\"retry_pending\":true}"
        );
        await mock.Client.Code.Sessions.RetryAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[]
            {
                "POST /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/retry",
            },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveShellOutput()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"cursor\":-9007199254740993,\"output\":\"sample\",\"skipped\":false}"
        );
        await mock.Client.Code.Sessions.RetrieveShellOutputAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "command_id"
        );
        Assert.Equal(
            new[]
            {
                "GET /api/v1/organizations/3fa85f64-5717-4562-b3fc-2c963f66afa6/harbors/3fa85f64-5717-4562-b3fc-2c963f66afa6/code/sessions/3fa85f64-5717-4562-b3fc-2c963f66afa6/shell/command_id/output",
            },
            mock.Requests
        );
    }
}
