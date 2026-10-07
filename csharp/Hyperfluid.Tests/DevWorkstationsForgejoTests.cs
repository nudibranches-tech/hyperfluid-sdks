// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsForgejoTests
{
    [Fact]
    public async Task ListDevForgejoRepositories()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"clone_url\":\"sample\",\"default_branch\":\"sample\",\"full_name\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsForgejo.ListDevForgejoRepositoriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories" }, mock.Requests);
    }

    [Fact]
    public async Task ListDevForgejoRepositoryBranches()
    {
        using var mock = new PerseidMock(200, "application/json", "[\"sample\"]");
        await mock.Client.DevWorkstationsForgejo.ListDevForgejoRepositoryBranchesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6"),
            "owner",
            "name"
        );
        Assert.Equal(
            new[] { "GET /api/dev/forgejo/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories/owner/name/branches" },
            mock.Requests
        );
    }
}
