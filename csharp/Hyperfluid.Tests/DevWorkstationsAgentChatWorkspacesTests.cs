// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsAgentChatWorkspacesTests
{
    [Fact]
    public async Task List()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branches\":[\"sample\"],\"current_branch\":\"sample\",\"worktrees\":[{\"branch\":\"sample\",\"is_main\":false,\"path\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsAgentChat.Workspaces.ListAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/workspaces" },
            mock.Requests
        );
    }

    [Fact]
    public async Task Prepare()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branch\":\"sample\",\"directory\":\"sample\",\"repo\":\"sample\",\"worktree\":true}"
        );
        await mock.Client.DevWorkstationsAgentChat.Workspaces.PrepareAsync(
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
