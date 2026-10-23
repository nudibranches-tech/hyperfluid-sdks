// this file is @generated
#pragma warning disable CS0612, CS0618 // the API may deprecate operations
using System;
using System.Threading.Tasks;
using Xunit;

namespace Hyperfluid.Tests;

public class DevWorkstationsScmTests
{
    [Fact]
    public async Task ListDevScmRepositories()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"clone_url\":\"sample\",\"default_branch\":\"sample\",\"full_name\":\"sample\",\"html_url\":\"sample\",\"private\":true,\"updated_at\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsScm.ListDevScmRepositoriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/dev/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories" }, mock.Requests);
    }

    [Fact]
    public async Task ListScmRepositories()
    {
        using var mock = new PerseidMock(
            200,
            "application/json",
            "[{\"clone_url\":\"sample\",\"default_branch\":\"sample\",\"full_name\":\"sample\",\"html_url\":\"sample\",\"private\":true,\"updated_at\":\"sample\"}]"
        );
        await mock.Client.DevWorkstationsScm.ListScmRepositoriesAsync(
            Guid.Parse("3fa85f64-5717-4562-b3fc-2c963f66afa6")
        );
        Assert.Equal(new[] { "GET /api/v1/scm/3fa85f64-5717-4562-b3fc-2c963f66afa6/repositories" }, mock.Requests);
    }
}
