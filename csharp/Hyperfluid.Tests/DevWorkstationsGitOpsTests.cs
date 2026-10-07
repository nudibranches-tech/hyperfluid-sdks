// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsGitOpsTests
{
    [Fact]
    public async Task ListDevWorkstationAgentGitBranches()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"branches\":[\"sample\"],\"current\":\"sample\"}");
        await mock.Client.DevWorkstationsGitOps.ListDevWorkstationAgentGitBranchesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/branches" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AgentGitCheckoutDevWorkstation()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"branches\":[\"sample\"],\"current\":\"sample\"}");
        await mock.Client.DevWorkstationsGitOps.AgentGitCheckoutDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CheckoutRequest>("{\"branch\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/checkout" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AgentGitCommitDevWorkstation()
    {
        using var mock = new PerseidMock(200, "application/json", "{\"sha\":\"sample\"}");
        await mock.Client.DevWorkstationsGitOps.AgentGitCommitDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.CommitRequest>("{\"message\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/commit" },
            mock.Requests
        );
    }

    [Fact]
    public async Task RetrieveDevWorkstationAgentGitDiff()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"clean\":false,\"diff\":\"sample\",\"files\":[{\"path\":\"sample\",\"status\":\"sample\"}]}"
        );
        await mock.Client.DevWorkstationsGitOps.RetrieveDevWorkstationAgentGitDiffAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/diff" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AgentGitDiscardDevWorkstation()
    {
        using var mock = new PerseidMock(204, null, "");
        await mock.Client.DevWorkstationsGitOps.AgentGitDiscardDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.DiscardRequest>("{\"path\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/discard" },
            mock.Requests
        );
    }

    [Fact]
    public async Task AgentGitDevWorkstation()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "{\"branch\":\"sample\",\"state\":\"sample\",\"url\":\"sample\"}"
        );
        await mock.Client.DevWorkstationsGitOps.AgentGitDevWorkstationAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            PerseidMock.Decode<global::Hyperfluid.Models.PrRequest>("{\"title\":\"sample\"}")
        );
        Assert.Equal(
            new[] { "POST /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/pr" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentGitPrs()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"checks\":\"failure\",\"from_workstation\":true,\"head_ref\":\"sample\",\"number\":9007199254740993,\"state\":\"sample\",\"title\":\"sample\",\"url\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsGitOps.ListDevWorkstationAgentGitPrsAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/prs" },
            mock.Requests
        );
    }

    [Fact]
    public async Task ListDevWorkstationAgentGitRepos()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"branch\":\"sample\",\"cloned\":true,\"dir\":\"sample\",\"dirty\":true,\"is_primary\":true,\"url\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsGitOps.ListDevWorkstationAgentGitReposAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(
            new[] { "GET /api/dev/workstations/3fa85f64-5717-4562-b3fc-2c963f66afa6/agent/git/repos" },
            mock.Requests
        );
    }
}
